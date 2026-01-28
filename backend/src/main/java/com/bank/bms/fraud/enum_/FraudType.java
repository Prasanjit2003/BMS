package com.bank.bms.fraud.enum_;

import lombok.Getter;

@Getter
public enum FraudType {

    TRANSACTION("Transaction related fraud"),
    LOGIN("Authentication or login fraud"),
    KYC("KYC or identity fraud"),
    LOAN("Loan related fraud"),
    ACCOUNT("Account misuse or takeover"),
    DEVICE("Suspicious device behavior"),
    GEO_LOCATION("Geographical anomaly");

    private final String description;

    FraudType(String description) {
        this.description = description;
    }
}
