package com.bank.bms.notification.enum_;

import lombok.Getter;

@Getter
public enum NotificationType {

    OTP("One time password"),
    TRANSACTION_ALERT("Transaction alert"),
    FRAUD_ALERT("Fraud alert"),
    LOGIN_ALERT("Login alert"),
    LOAN_ALERT("Loan related alert"),
    ACCOUNT_ALERT("Account related alert"),
    SYSTEM_ALERT("System notification");

    private final String description;

    NotificationType(String description) {
        this.description = description;
    }
}
