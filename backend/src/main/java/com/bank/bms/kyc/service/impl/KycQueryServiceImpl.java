package com.bank.bms.kyc.service.impl;

import com.bank.bms.kyc.dto.request.SearchKycRequest;
import com.bank.bms.kyc.dto.response.KycCaseResponse;
import com.bank.bms.kyc.dto.response.PagedKycResponse;
import com.bank.bms.kyc.entity.KycCase;
import com.bank.bms.kyc.repository.KycCaseRepository;
import com.bank.bms.kyc.service.KycQueryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class KycQueryServiceImpl implements KycQueryService {

    private final KycCaseRepository kycCaseRepository;

    public KycQueryServiceImpl(KycCaseRepository kycCaseRepository) {
        this.kycCaseRepository = kycCaseRepository;
    }

    @Override
    public PagedKycResponse search(SearchKycRequest request, Pageable pageable) {

        Page<KycCase> page;

        if (request.getStatus() != null) {
            page = kycCaseRepository.findByStatus(request.getStatus(), pageable);
        } else {
            page = kycCaseRepository.findAll(pageable);
        }

        return PagedKycResponse.builder()
                .cases(page.getContent().stream()
                        .map(this::map)
                        .collect(Collectors.toList()))
                .page(pageable.getPageNumber())
                .size(pageable.getPageSize())
                .totalElements(page.getTotalElements())
                .build();
    }

    private KycCaseResponse map(KycCase kycCase) {
        return KycCaseResponse.builder()
                .kycCaseId(kycCase.getId())
                .userId(kycCase.getUserId())
                .status(kycCase.getStatus())
                .verificationLevel(kycCase.getVerificationLevel())
                .expiryDate(kycCase.getExpiryDate())
                .build();
    }
}
