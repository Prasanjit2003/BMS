package com.bank.bms.fraud.enum_;

import lombok.Getter;

@Getter
public enum FraudActionType {

    ACCOUNT_FREEZE("Freeze customer account"),
    TRANSACTION_BLOCK("Block transaction"),
    LOGIN_BLOCK("Block login access"),
    OTP_VERIFICATION("Trigger OTP verification"),
    DEVICE_BLOCK("Block device"),
    IP_BLACKLIST("Blacklist IP address"),
    CUSTOMER_NOTIFICATION("Notify customer"),
    ESCALATE_TO_ADMIN("Escalate to admin");

    private final String description;

    FraudActionType(String description) {
        this.description = description;
    }
}
