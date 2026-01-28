package com.bank.bms.account.service.impl;

import com.bank.bms.account.dto.request.SearchAccountRequest;
import com.bank.bms.account.dto.response.AccountResponse;
import com.bank.bms.account.dto.response.PagedAccountResponse;
import com.bank.bms.account.entity.Account;
import com.bank.bms.account.repository.AccountRepository;
import com.bank.bms.account.service.AccountQueryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AccountQueryServiceImpl implements AccountQueryService {

    private final AccountRepository accountRepository;

    public AccountQueryServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public PagedAccountResponse search(SearchAccountRequest request, Pageable pageable) {

        Page<Account> page;

        if (request.getStatus() != null) {
            page = accountRepository.findByStatus(request.getStatus(), pageable);
        } else if (request.getAccountType() != null) {
            page = accountRepository.findByAccountType(request.getAccountType(), pageable);
        } else {
            page = accountRepository.findAll(pageable);
        }

        return PagedAccountResponse.builder()
                .accounts(page.getContent().stream()
                        .map(acc -> AccountResponse.builder()
                                .accountId(acc.getId())
                                .accountNumber(acc.getAccountNumber())
                                .accountType(acc.getAccountType())
                                .status(acc.getStatus())
                                .source(acc.getSource())
                                .debitBlocked(acc.isDebitBlocked())
                                .creditBlocked(acc.isCreditBlocked())
                                .build())
                        .toList())
                .page(pageable.getPageNumber())
                .size(pageable.getPageSize())
                .totalElements(page.getTotalElements())
                .build();
    }
}
