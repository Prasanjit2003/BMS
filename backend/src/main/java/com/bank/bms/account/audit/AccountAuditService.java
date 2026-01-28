package com.bank.bms.account.audit;

public interface AccountAuditService {

    void log(Long accountId, Long userId, String action, String actor);
}
