package com.bank.bms.user.service.impl;

import org.springframework.stereotype.Service;

import com.bank.bms.auth.entity.AuthUser;
import com.bank.bms.auth.repository.AuthUserRepository;
import com.bank.bms.auth.service.EmailService;
import com.bank.bms.user.audit.UserAuditService;
import com.bank.bms.user.dto.request.CreateUserRequest;
import com.bank.bms.user.dto.request.UpdateUserStatusRequest;
import com.bank.bms.user.dto.response.UserResponse;
import com.bank.bms.user.entity.User;
import com.bank.bms.user.entity.UserStatusHistory;
import com.bank.bms.user.enum_.UserStatus;
import com.bank.bms.user.enum_.UserType;
import com.bank.bms.user.event.UserEventProducer;
import com.bank.bms.user.event.UserEventType;
import com.bank.bms.user.exception.UserNotFoundException;
import com.bank.bms.user.repository.UserRepository;
import com.bank.bms.user.repository.UserStatusHistoryRepository;
import com.bank.bms.user.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;
    private final UserStatusHistoryRepository historyRepo;
    private final UserAuditService audit;
    private final UserEventProducer events;
    private final EmailService emailService;
    private final AuthUserRepository authUserRepo;

    public UserServiceImpl(UserRepository userRepo,
                           UserStatusHistoryRepository historyRepo,
                           UserAuditService audit,
                           UserEventProducer events,
                           EmailService emailService,
                           AuthUserRepository authUserRepo) {
        this.userRepo = userRepo;
        this.historyRepo = historyRepo;
        this.audit = audit;
        this.events = events;
        this.emailService = emailService;
        this.authUserRepo = authUserRepo;
    }

    @Override
    public UserResponse createUser(CreateUserRequest req, String actor) {

        User user = userRepo.save(
                User.builder()
                        .authUserId(req.getAuthUserId())
                        .userType(req.getUserType())
                        .source(req.getSource())
                        .status(
                                req.getUserType() == UserType.CUSTOMER
                                        ? UserStatus.ACTIVE
                                        : UserStatus.INACTIVE
                        )
                        .build()
        );

        audit.log(user.getId(), "USER_CREATED", actor);
        events.publish(UserEventType.USER_CREATED, user.getId());

        return map(user);
    }

    @Override
    public UserResponse updateStatus(Long userId, UpdateUserStatusRequest req, String actor) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        historyRepo.save(
                UserStatusHistory.builder()
                        .userId(userId)
                        .oldStatus(user.getStatus())
                        .newStatus(req.getStatus())
                        .changedBy(actor)
                        .build()
        );

        user.setStatus(req.getStatus());
        userRepo.save(user);

        audit.log(userId, "STATUS_CHANGED", actor);
        events.publish(UserEventType.USER_STATUS_CHANGED, userId);

        sendStatusEmail(user);

        return map(user);
    }

    @Override
    public void softDelete(Long userId, String actor) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        user.setDeleted(true);
        userRepo.save(user);

        audit.log(userId, "USER_DELETED", actor);
    }

    private void sendStatusEmail(User user) {

        AuthUser authUser = authUserRepo.findById(user.getAuthUserId()).orElse(null);
        if (authUser == null) {
            return;
        }

        String email = authUser.getEmail();

        if (user.getStatus() == UserStatus.ACTIVE) {
            emailService.sendAccountActivated(email);
        }

        if (user.getStatus() == UserStatus.BLOCKED) {
            emailService.sendAccountRejected(email);
        }

    }

    private UserResponse map(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .authUserId(user.getAuthUserId())
                .userType(user.getUserType())
                .status(user.getStatus())
                .source(user.getSource())
                .build();
    }
}
