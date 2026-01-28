package com.bank.bms.kyc.controller;

import com.bank.bms.kyc.dto.request.RejectKycRequest;
import com.bank.bms.kyc.dto.request.VerifyKycRequest;
import com.bank.bms.kyc.service.KycVerificationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employee/kyc")
public class EmployeeKycController {

    private final KycVerificationService kycVerificationService;

    public EmployeeKycController(KycVerificationService kycVerificationService) {
        this.kycVerificationService = kycVerificationService;
    }

    @PostMapping("/{userId}/verify")
    public void verifyKyc(
            @PathVariable Long userId,
            @Valid @RequestBody VerifyKycRequest request,
            @RequestHeader("X-Actor") String actor
    ) {
        kycVerificationService.verify(userId, request, actor);
    }

    @PostMapping("/{userId}/reject")
    public void rejectKyc(
            @PathVariable Long userId,
            @Valid @RequestBody RejectKycRequest request,
            @RequestHeader("X-Actor") String actor
    ) {
        kycVerificationService.reject(userId, request, actor);
    }
}
