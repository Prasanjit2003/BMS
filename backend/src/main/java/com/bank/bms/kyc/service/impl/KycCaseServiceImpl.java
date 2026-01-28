package com.bank.bms.kyc.service.impl;

import com.bank.bms.kyc.audit.KycAuditService;
import com.bank.bms.kyc.dto.request.UploadKycDocumentRequest;
import com.bank.bms.kyc.dto.response.KycCaseResponse;
import com.bank.bms.kyc.dto.response.KycStatusResponse;
import com.bank.bms.kyc.entity.KycCase;
import com.bank.bms.kyc.enum_.KycStatus;
import com.bank.bms.kyc.event.KycEventProducer;
import com.bank.bms.kyc.event.KycEventType;
import com.bank.bms.kyc.repository.KycCaseRepository;
import com.bank.bms.kyc.service.KycCaseService;
import org.springframework.stereotype.Service;

@Service
public class KycCaseServiceImpl implements KycCaseService {

    private final KycCaseRepository kycCaseRepository;
    private final KycEventProducer eventProducer;
    private final KycAuditService auditService;

    public KycCaseServiceImpl(
            KycCaseRepository kycCaseRepository,
            KycEventProducer eventProducer,
            KycAuditService auditService
    ) {
        this.kycCaseRepository = kycCaseRepository;
        this.eventProducer = eventProducer;
        this.auditService = auditService;
    }

    @Override
    public KycStatusResponse submitKyc(Long userId, UploadKycDocumentRequest request) {

        KycCase kycCase = kycCaseRepository.findByUserId(userId)
                .orElseGet(() -> kycCaseRepository.save(
                        KycCase.builder()
                                .userId(userId)
                                .status(KycStatus.PENDING)
                                .build()
                ));

        kycCase.setStatus(KycStatus.PENDING);
        kycCaseRepository.save(kycCase);

        eventProducer.publish(KycEventType.KYC_SUBMITTED, userId, kycCase.getId());
        auditService.log(userId, kycCase.getId(), "KYC_SUBMITTED", "CUSTOMER");

        return KycStatusResponse.builder()
                .userId(userId)
                .status(kycCase.getStatus())
                .build();
    }

    @Override
    public KycCaseResponse getKycCase(Long userId) {

        KycCase kycCase = kycCaseRepository.findByUserId(userId).orElseThrow();

        return KycCaseResponse.builder()
                .kycCaseId(kycCase.getId())
                .userId(kycCase.getUserId())
                .status(kycCase.getStatus())
                .verificationLevel(kycCase.getVerificationLevel())
                .expiryDate(kycCase.getExpiryDate())
                .build();
    }
}
