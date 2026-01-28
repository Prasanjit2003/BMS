package com.bank.bms.account.service.impl;

import com.bank.bms.account.audit.AccountAuditService;
import com.bank.bms.account.entity.Account;
import com.bank.bms.account.entity.AccountStatusHistory;
import com.bank.bms.account.enum_.AccountStatus;
import com.bank.bms.account.event.AccountEventProducer;
import com.bank.bms.account.event.AccountEventType;
import com.bank.bms.account.repository.AccountRepository;
import com.bank.bms.account.repository.AccountStatusHistoryRepository;
import com.bank.bms.account.service.AccountApprovalService;
import org.springframework.stereotype.Service;

@Service
public class AccountApprovalServiceImpl implements AccountApprovalService {

    private final AccountRepository accountRepository;
    private final AccountStatusHistoryRepository historyRepository;
    private final AccountAuditService auditService;
    private final AccountEventProducer eventProducer;

    public AccountApprovalServiceImpl(
            AccountRepository accountRepository,
            AccountStatusHistoryRepository historyRepository,
            AccountAuditService auditService,
            AccountEventProducer eventProducer
    ) {
        this.accountRepository = accountRepository;
        this.historyRepository = historyRepository;
        this.auditService = auditService;
        this.eventProducer = eventProducer;
    }

    @Override
    public void approve(Long accountId, String approvedBy) {

        Account account = accountRepository.findById(accountId).orElseThrow();
        AccountStatus oldStatus = account.getStatus();

        account.setStatus(AccountStatus.ACTIVE);
        accountRepository.save(account);

        historyRepository.save(
                AccountStatusHistory.builder()
                        .accountId(accountId)
                        .oldStatus(oldStatus)
                        .newStatus(AccountStatus.ACTIVE)
                        .changedBy(approvedBy)
                        .build()
        );

        auditService.log(accountId, account.getUserId(), "ACCOUNT_APPROVED", approvedBy);
        eventProducer.publish(AccountEventType.ACCOUNT_APPROVED, accountId, account.getUserId());
    }

    @Override
    public void reject(Long accountId, String rejectedBy) {

        Account account = accountRepository.findById(accountId).orElseThrow();
        AccountStatus oldStatus = account.getStatus();

        account.setStatus(AccountStatus.CLOSED);
        accountRepository.save(account);

        historyRepository.save(
                AccountStatusHistory.builder()
                        .accountId(accountId)
                        .oldStatus(oldStatus)
                        .newStatus(AccountStatus.CLOSED)
                        .changedBy(rejectedBy)
                        .build()
        );

        auditService.log(accountId, account.getUserId(), "ACCOUNT_REJECTED", rejectedBy);
        eventProducer.publish(AccountEventType.ACCOUNT_CLOSED, accountId, account.getUserId());
    }
}
