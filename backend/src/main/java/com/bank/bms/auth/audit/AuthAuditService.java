package com.bank.bms.auth.audit;

public interface AuthAuditService {

    void log(
        Long userId,
        String action,
        String description,
        String ipAddress,
        String userAgent
    );
}
