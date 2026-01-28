package com.bank.bms.compliance.enum_;

import lombok.Getter;

@Getter
public enum ComplianceModuleType {

    TXN("Transaction"),
    LOAN("Loan"),
    KYC("KYC"),
    FRAUD("Fraud"),
    ACCOUNT("Account");

    private final String description;

    ComplianceModuleType(String description) {
        this.description = description;
    }
}
