package com.bank.bms.transaction.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class TransactionRulesConfig {

    @Value("${transaction.max.amount:1000000}")
    private BigDecimal maxTransactionAmount;

    @Value("${transaction.daily.limit:5000000}")
    private BigDecimal dailyLimit;

    @Value("${transaction.approval.threshold:200000}")
    private BigDecimal approvalThreshold;

    @Value("${transaction.max.retries:3}")
    private int maxRetries;

    public BigDecimal getMaxTransactionAmount() {
        return maxTransactionAmount;
    }

    public BigDecimal getDailyLimit() {
        return dailyLimit;
    }

    public BigDecimal getApprovalThreshold() {
        return approvalThreshold;
    }

    public int getMaxRetries() {
        return maxRetries;
    }
}
