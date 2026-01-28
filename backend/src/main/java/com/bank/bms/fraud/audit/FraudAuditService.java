package com.bank.bms.fraud.audit;

public interface FraudAuditService {

    void logAction(
            Long fraudCaseId,
            Long userId,
            String action,
            Long performedBy,
            String remarks
    );
}
