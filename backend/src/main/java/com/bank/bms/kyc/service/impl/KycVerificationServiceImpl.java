package com.bank.bms.kyc.service.impl;

import com.bank.bms.kyc.audit.KycAuditService;
import com.bank.bms.kyc.dto.request.RejectKycRequest;
import com.bank.bms.kyc.dto.request.VerifyKycRequest;
import com.bank.bms.kyc.entity.KycCase;
import com.bank.bms.kyc.entity.KycVerificationHistory;
import com.bank.bms.kyc.enum_.KycStatus;
import com.bank.bms.kyc.event.KycEventProducer;
import com.bank.bms.kyc.event.KycEventType;
import com.bank.bms.kyc.repository.KycCaseRepository;
import com.bank.bms.kyc.repository.KycVerificationHistoryRepository;
import com.bank.bms.kyc.service.KycVerificationService;
import org.springframework.stereotype.Service;

@Service
public class KycVerificationServiceImpl implements KycVerificationService {

    private final KycCaseRepository kycCaseRepository;
    private final KycVerificationHistoryRepository historyRepository;
    private final KycEventProducer eventProducer;
    private final KycAuditService auditService;

    public KycVerificationServiceImpl(
            KycCaseRepository kycCaseRepository,
            KycVerificationHistoryRepository historyRepository,
            KycEventProducer eventProducer,
            KycAuditService auditService
    ) {
        this.kycCaseRepository = kycCaseRepository;
        this.historyRepository = historyRepository;
        this.eventProducer = eventProducer;
        this.auditService = auditService;
    }

    @Override
    public void verify(Long userId, VerifyKycRequest request, String actor) {

        KycCase kycCase = kycCaseRepository.findByUserId(userId).orElseThrow();
        kycCase.setStatus(KycStatus.VERIFIED);
        kycCase.setVerificationLevel(request.getVerificationLevel());
        kycCaseRepository.save(kycCase);

        historyRepository.save(
                KycVerificationHistory.builder()
                        .kycCaseId(kycCase.getId())
                        .status(KycStatus.VERIFIED)
                        .verifiedBy(actor)
                        .build()
        );

        eventProducer.publish(KycEventType.KYC_VERIFIED, userId, kycCase.getId());
        auditService.log(userId, kycCase.getId(), "KYC_VERIFIED", actor);
    }

    @Override
    public void reject(Long userId, RejectKycRequest request, String actor) {

        KycCase kycCase = kycCaseRepository.findByUserId(userId).orElseThrow();
        kycCase.setStatus(KycStatus.REJECTED);
        kycCaseRepository.save(kycCase);

        historyRepository.save(
                KycVerificationHistory.builder()
                        .kycCaseId(kycCase.getId())
                        .status(KycStatus.REJECTED)
                        .rejectionReason(request.getReason())
                        .verifiedBy(actor)
                        .build()
        );

        eventProducer.publish(KycEventType.KYC_REJECTED, userId, kycCase.getId());
        auditService.log(userId, kycCase.getId(), "KYC_REJECTED", actor);
    }
}
