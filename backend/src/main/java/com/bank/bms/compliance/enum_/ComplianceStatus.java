package com.bank.bms.compliance.enum_;

import lombok.Getter;

@Getter
public enum ComplianceStatus {

    COMPLIANT("Compliant"),
    NON_COMPLIANT("Non compliant"),
    EXCEPTION("Exception");

    private final String description;

    ComplianceStatus(String description) {
        this.description = description;
    }
}
