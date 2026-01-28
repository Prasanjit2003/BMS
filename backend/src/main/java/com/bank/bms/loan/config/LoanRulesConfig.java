package com.bank.bms.loan.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class LoanRulesConfig {

    @Value("${loan.interest.default-rate:10.5}")
    private BigDecimal defaultInterestRate;

    @Value("${loan.penalty.late-payment-rate:2.0}")
    private BigDecimal latePaymentPenaltyRate;

    @Value("${loan.prepayment.penalty-rate:1.0}")
    private BigDecimal prepaymentPenaltyRate;

    @Value("${loan.npa.days:90}")
    private int npaDays;

    public BigDecimal getDefaultInterestRate() {
        return defaultInterestRate;
    }

    public BigDecimal getLatePaymentPenaltyRate() {
        return latePaymentPenaltyRate;
    }

    public BigDecimal getPrepaymentPenaltyRate() {
        return prepaymentPenaltyRate;
    }

    public int getNpaDays() {
        return npaDays;
    }
}
