package com.bank.bms.auth.service.impl;

import java.time.LocalDateTime;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.bank.bms.auth.audit.AuthAuditService;
import com.bank.bms.auth.dto.request.LoginRequest;
import com.bank.bms.auth.dto.request.RegisterRequest;
import com.bank.bms.auth.dto.response.LoginResponse;
import com.bank.bms.auth.entity.AuthUser;
import com.bank.bms.auth.enum_.AccountLockStatus;
import com.bank.bms.auth.enum_.AuthRole;
import com.bank.bms.auth.event.AuthEventProducer;
import com.bank.bms.auth.event.AuthEventType;
import com.bank.bms.auth.exception.AccountLockedException;
import com.bank.bms.auth.exception.AuthenticationFailedException;
import com.bank.bms.auth.repository.AuthUserRepository;
import com.bank.bms.auth.service.AuthService;
import com.bank.bms.auth.service.OtpService;
import com.bank.bms.user.dto.request.CreateUserRequest;
import com.bank.bms.user.enum_.UserSource;
import com.bank.bms.user.enum_.UserType;
import com.bank.bms.user.service.UserService;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class AuthServiceImpl implements AuthService {

    private static final int MAX_FAILURES = 5;
    private static final int LOCK_MINUTES = 15;

    private final UserService userService;
    private final AuthUserRepository repo;
    private final BCryptPasswordEncoder encoder;
    private final OtpService otpService;
    private final AuthAuditService audit;
    private final AuthEventProducer events;

    public AuthServiceImpl(AuthUserRepository repo,
                           BCryptPasswordEncoder encoder,
                           OtpService otpService,
                           AuthAuditService audit,
                           AuthEventProducer events,
                           UserService userService) {
        this.repo = repo;
        this.encoder = encoder;
        this.otpService = otpService;
        this.audit = audit;
        this.events = events;
        this.userService =  userService;
    }

    private UserType mapRoleToUserType(AuthRole role) {
        return switch (role) {
            case CUSTOMER -> UserType.CUSTOMER;
            case EMPLOYEE -> UserType.EMPLOYEE;
            case ADMIN -> UserType.EMPLOYEE;
        };
    }

    @Override
    public LoginResponse login(LoginRequest req, HttpServletRequest http) {

        AuthUser user = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new AuthenticationFailedException("Invalid credentials"));

        if (user.getLockStatus() == AccountLockStatus.LOCKED &&
            user.getLockUntil().isAfter(LocalDateTime.now())) {
            throw new AccountLockedException("Account locked");
        }
        
        if (user.getLockStatus() == AccountLockStatus.LOCKED) {
            throw new AccountLockedException("User account rejected by admin");
        }

        if (!encoder.matches(req.getPassword(), user.getPasswordHash())) {

            user.setFailedAttempts(user.getFailedAttempts() + 1);

            if (user.getFailedAttempts() >= MAX_FAILURES) {
                user.setLockStatus(AccountLockStatus.LOCKED);
                user.setLockUntil(LocalDateTime.now().plusMinutes(LOCK_MINUTES));
                events.publish(AuthEventType.ACCOUNT_LOCKED, user.getId(), "Account locked");
            }

            repo.save(user);
            audit.log(user.getId(), "LOGIN_FAILED", "Invalid password",
                    http.getRemoteAddr(), http.getHeader("User-Agent"));

            throw new AuthenticationFailedException("Invalid credentials");
        }

        user.setFailedAttempts(0);
        user.setLockStatus(AccountLockStatus.UNLOCKED);
        repo.save(user);

        otpService.generateOtp(user.getEmail());

        audit.log(user.getId(), "OTP_SENT", "OTP generated",
                http.getRemoteAddr(), http.getHeader("User-Agent"));

        events.publish(AuthEventType.OTP_SENT, user.getId(), "OTP sent");

        return new LoginResponse("OTP sent to registered email");
    }
    
    @Override
    public void register(RegisterRequest request) {

        if (repo.findByEmail(request.getEmail()).isPresent()) {
            throw new AuthenticationFailedException("Email already registered");
        }

        AuthUser authUser = repo.save(
                AuthUser.builder()
                        .email(request.getEmail())
                        .passwordHash(encoder.encode(request.getPassword()))
                        .role(request.getRole())
                        .lockStatus(AccountLockStatus.UNLOCKED)
                        .failedAttempts(0)
                        .build()
        );

        CreateUserRequest userRequest = new CreateUserRequest();
        userRequest.setAuthUserId(authUser.getId());
        userRequest.setUserType(mapRoleToUserType(request.getRole()));
        userRequest.setSource(UserSource.DIGITAL);

        userService.createUser(userRequest, request.getEmail());

        audit.log(
                authUser.getId(),
                "USER_REGISTERED",
                "Registration successful",
                null,
                null
        );

        events.publish(
                AuthEventType.USER_REGISTERED,
                authUser.getId(),
                "User registered"
        );
    }
  
}
