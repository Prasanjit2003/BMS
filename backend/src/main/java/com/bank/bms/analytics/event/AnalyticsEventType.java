package com.bank.bms.analytics.event;

import lombok.Getter;

@Getter
public enum AnalyticsEventType {

    TXN_CREATED("Transaction created"),
    LOAN_APPROVED("Loan approved"),
    FRAUD_CONFIRMED("Fraud confirmed"),
    ACCOUNT_CREATED("Account created"),
    CUSTOMER_CREATED("Customer created");

    private final String description;

    AnalyticsEventType(String description) {
        this.description = description;
    }
}
