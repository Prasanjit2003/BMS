package com.bank.bms.kyc.audit;

import org.springframework.stereotype.Service;

@Service
public class KycAuditServiceImpl implements KycAuditService {

    private final KycAuditRepository kycAuditRepository;

    public KycAuditServiceImpl(KycAuditRepository kycAuditRepository) {
        this.kycAuditRepository = kycAuditRepository;
    }

    @Override
    public void log(Long userId, Long kycCaseId, String action, String actor) {
        kycAuditRepository.save(
                KycAuditLog.builder()
                        .userId(userId)
                        .kycCaseId(kycCaseId)
                        .action(action)
                        .actor(actor)
                        .build()
        );
    }
}
