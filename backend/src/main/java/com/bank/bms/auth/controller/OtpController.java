package com.bank.bms.auth.controller;

import com.bank.bms.auth.dto.request.OtpVerifyRequest;
import com.bank.bms.auth.dto.response.TokenResponse;
import com.bank.bms.auth.repository.AuthUserRepository;
import com.bank.bms.auth.service.OtpService;
import com.bank.bms.auth.service.TokenService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth/otp")
public class OtpController {

    private final OtpService otpService;
    private final TokenService tokenService;
    private final AuthUserRepository repo;

    public OtpController(OtpService otpService,
                         TokenService tokenService,
                         AuthUserRepository repo) {
        this.otpService = otpService;
        this.tokenService = tokenService;
        this.repo = repo;
    }

    @PostMapping("/verify")
    public TokenResponse verify(@RequestBody OtpVerifyRequest req) {

        if (!otpService.verifyOtp(req.getEmail(), req.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }

        var user = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return tokenService.generateTokens(
                user.getId(),
                user.getEmail(),
                user.getRole() 
        );
    }
}
