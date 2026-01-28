package com.bank.bms.account.audit;

import org.springframework.stereotype.Service;

@Service
public class AccountAuditServiceImpl implements AccountAuditService {

    private final AccountAuditRepository accountAuditRepository;

    public AccountAuditServiceImpl(AccountAuditRepository accountAuditRepository) {
        this.accountAuditRepository = accountAuditRepository;
    }

    @Override
    public void log(Long accountId, Long userId, String action, String actor) {
        accountAuditRepository.save(
                AccountAuditLog.builder()
                        .accountId(accountId)
                        .userId(userId)
                        .action(action)
                        .actor(actor)
                        .build()
        );
    }
}
