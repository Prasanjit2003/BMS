package com.bank.bms.fraud.enum_;

import lombok.Getter;

@Getter
public enum FraudCaseOutcome {

    CONFIRMED_FRAUD("Fraud confirmed"),
    FALSE_POSITIVE("False positive"),
    INCONCLUSIVE("Unable to conclude"),
    CUSTOMER_ERROR("Customer initiated error"),
    SYSTEM_ERROR("System or technical issue");

    private final String description;

    FraudCaseOutcome(String description) {
        this.description = description;
    }
}
