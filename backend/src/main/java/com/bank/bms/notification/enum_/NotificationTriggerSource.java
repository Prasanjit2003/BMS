package com.bank.bms.notification.enum_;

import lombok.Getter;

@Getter
public enum NotificationTriggerSource {

    AUTH("Authentication module"),
    TRANSACTION("Transaction module"),
    LOAN("Loan module"),
    FRAUD("Fraud module"),
    ACCOUNT("Account module"),
    ADMIN("Admin initiated");

    private final String description;

    NotificationTriggerSource(String description) {
        this.description = description;
    }
}
