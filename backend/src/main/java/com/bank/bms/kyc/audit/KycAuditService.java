package com.bank.bms.kyc.audit;

public interface KycAuditService {

    void log(Long userId, Long kycCaseId, String action, String actor);
}
