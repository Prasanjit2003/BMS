package com.bank.bms.kyc.controller;

import com.bank.bms.kyc.dto.request.UploadKycDocumentRequest;
import com.bank.bms.kyc.dto.response.KycCaseResponse;
import com.bank.bms.kyc.dto.response.KycStatusResponse;
import com.bank.bms.kyc.service.KycCaseService;
import com.bank.bms.kyc.service.KycDocumentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer/kyc")
public class CustomerKycController {

    private final KycCaseService kycCaseService;
    private final KycDocumentService kycDocumentService;

    public CustomerKycController(
            KycCaseService kycCaseService,
            KycDocumentService kycDocumentService
    ) {
        this.kycCaseService = kycCaseService;
        this.kycDocumentService = kycDocumentService;
    }

    @PostMapping("/{userId}/submit")
    public KycStatusResponse submitKyc(
            @PathVariable Long userId,
            @Valid @RequestBody UploadKycDocumentRequest request
    ) {
        return kycCaseService.submitKyc(userId, request);
    }

    @GetMapping("/{userId}")
    public KycCaseResponse getKycStatus(@PathVariable Long userId) {
        return kycCaseService.getKycCase(userId);
    }
}
