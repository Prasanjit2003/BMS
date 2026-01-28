package com.bank.bms.user.audit;

public interface UserAuditService {
    void log(Long userId, String action, String actor);
}
