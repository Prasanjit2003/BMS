package com.bank.bms.account.service;

import java.math.BigDecimal;

public interface AccountBalanceService {

    void credit(Long accountId, BigDecimal amount);

    void debit(Long accountId, BigDecimal amount);
}
