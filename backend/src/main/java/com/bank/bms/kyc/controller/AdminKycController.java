package com.bank.bms.kyc.controller;

import com.bank.bms.kyc.dto.request.SearchKycRequest;
import com.bank.bms.kyc.dto.response.PagedKycResponse;
import com.bank.bms.kyc.service.KycQueryService;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/kyc")
public class AdminKycController {

    private final KycQueryService kycQueryService;

    public AdminKycController(KycQueryService kycQueryService) {
        this.kycQueryService = kycQueryService;
    }

    @PostMapping("/search")
    public PagedKycResponse search(
            @RequestBody SearchKycRequest request,
            Pageable pageable
    ) {
        return kycQueryService.search(request, pageable);
    }
}
