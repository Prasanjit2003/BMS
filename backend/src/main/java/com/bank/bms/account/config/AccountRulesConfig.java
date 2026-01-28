package com.bank.bms.account.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class AccountRulesConfig {

    @Value("${account.savings.min-balance:1000}")
    private BigDecimal savingsMinBalance;

    @Value("${account.current.overdraft.limit:0}")
    private BigDecimal currentOverdraftLimit;

    @Value("${account.dormant.months:12}")
    private int dormantMonths;

    public BigDecimal getSavingsMinBalance() {
        return savingsMinBalance;
    }

    public BigDecimal getCurrentOverdraftLimit() {
        return currentOverdraftLimit;
    }

    public int getDormantMonths() {
        return dormantMonths;
    }
}
