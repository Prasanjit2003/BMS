package com.bank.bms.account.service.impl;

import com.bank.bms.account.audit.AccountAuditService;
import com.bank.bms.account.dto.request.CreateAccountRequest;
import com.bank.bms.account.dto.response.AccountResponse;
import com.bank.bms.account.entity.Account;
import com.bank.bms.account.entity.AccountBalance;
import com.bank.bms.account.enum_.AccountStatus;
import com.bank.bms.account.event.AccountEventProducer;
import com.bank.bms.account.event.AccountEventType;
import com.bank.bms.account.repository.AccountBalanceRepository;
import com.bank.bms.account.repository.AccountRepository;
import com.bank.bms.account.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final AccountBalanceRepository balanceRepository;
    private final AccountEventProducer eventProducer;
    private final AccountAuditService auditService;

    public AccountServiceImpl(
            AccountRepository accountRepository,
            AccountBalanceRepository balanceRepository,
            AccountEventProducer eventProducer,
            AccountAuditService auditService
    ) {
        this.accountRepository = accountRepository;
        this.balanceRepository = balanceRepository;
        this.eventProducer = eventProducer;
        this.auditService = auditService;
    }

    @Override
    public AccountResponse createAccount(CreateAccountRequest request) {

        Account account = accountRepository.save(
                Account.builder()
                        .accountNumber(UUID.randomUUID().toString())
                        .userId(request.getUserId())
                        .accountType(request.getAccountType())
                        .source(request.getSource())
                        .status(AccountStatus.PENDING_APPROVAL)
                        .build()
        );

        balanceRepository.save(
                AccountBalance.builder()
                        .accountId(account.getId())
                        .build()
        );

        auditService.log(account.getId(), request.getUserId(), "ACCOUNT_CREATED", "SYSTEM");
        eventProducer.publish(AccountEventType.ACCOUNT_CREATED, account.getId(), request.getUserId());

        return AccountResponse.builder()
                .accountId(account.getId())
                .accountNumber(account.getAccountNumber())
                .accountType(account.getAccountType())
                .status(account.getStatus())
                .source(account.getSource())
                .availableBalance(account.getId() != null ? account.getId().longValue() == -1 ? null : null : null)
                .debitBlocked(account.isDebitBlocked())
                .creditBlocked(account.isCreditBlocked())
                .build();
    }

    @Override
    public List<AccountResponse> getAccountsByUser(Long userId) {

        return accountRepository.findByUserId(userId)
                .stream()
                .map(acc -> AccountResponse.builder()
                        .accountId(acc.getId())
                        .accountNumber(acc.getAccountNumber())
                        .accountType(acc.getAccountType())
                        .status(acc.getStatus())
                        .source(acc.getSource())
                        .debitBlocked(acc.isDebitBlocked())
                        .creditBlocked(acc.isCreditBlocked())
                        .build())
                .toList();
    }
}
