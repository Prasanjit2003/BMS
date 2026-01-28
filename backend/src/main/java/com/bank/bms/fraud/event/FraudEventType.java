package com.bank.bms.fraud.event;

import lombok.Getter;

@Getter
public enum FraudEventType {

    ALERT_RAISED("Fraud alert raised"),
    CASE_CREATED("Fraud case created"),
    CASE_ASSIGNED("Fraud case assigned to employee"),
    CASE_UPDATED("Fraud case updated"),
    CASE_ESCALATED("Fraud case escalated"),
    CASE_CLOSED("Fraud case closed"),

    ACCOUNT_BLOCKED("Customer account blocked"),
    ACCOUNT_UNBLOCKED("Customer account unblocked"),

    TRANSACTION_BLOCKED("Transaction blocked due to fraud"),
    LOGIN_BLOCKED("Login blocked due to fraud"),

    OTP_TRIGGERED("OTP triggered for step-up authentication"),

    BLACKLIST_ADDED("Blacklist entry added"),
    BLACKLIST_REMOVED("Blacklist entry removed"),

    FALSE_POSITIVE_MARKED("Fraud marked as false positive"),
    FRAUD_CONFIRMED("Fraud confirmed");

    private final String description;

    FraudEventType(String description) {
        this.description = description;
    }
}
