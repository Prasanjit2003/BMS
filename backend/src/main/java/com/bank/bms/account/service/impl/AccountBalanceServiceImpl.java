package com.bank.bms.account.service.impl;

import com.bank.bms.account.entity.AccountBalance;
import com.bank.bms.account.repository.AccountBalanceRepository;
import com.bank.bms.account.service.AccountBalanceService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountBalanceServiceImpl implements AccountBalanceService {

    private final AccountBalanceRepository balanceRepository;

    public AccountBalanceServiceImpl(AccountBalanceRepository balanceRepository) {
        this.balanceRepository = balanceRepository;
    }

    @Override
    public void credit(Long accountId, BigDecimal amount) {

        AccountBalance balance = balanceRepository.findByAccountId(accountId).orElseThrow();
        balance.setLedgerBalance(balance.getLedgerBalance().add(amount));
        balance.setAvailableBalance(balance.getAvailableBalance().add(amount));
        balanceRepository.save(balance);
    }

    @Override
    public void debit(Long accountId, BigDecimal amount) {

        AccountBalance balance = balanceRepository.findByAccountId(accountId).orElseThrow();
        balance.setLedgerBalance(balance.getLedgerBalance().subtract(amount));
        balance.setAvailableBalance(balance.getAvailableBalance().subtract(amount));
        balanceRepository.save(balance);
    }
}
