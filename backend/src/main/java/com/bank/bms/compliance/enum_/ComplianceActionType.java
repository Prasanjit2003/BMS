package com.bank.bms.compliance.enum_;

import lombok.Getter;

@Getter
public enum ComplianceActionType {

    OVERRIDE("Override"),
    BYPASS("Bypass"),
    MANUAL_APPROVAL("Manual approval");

    private final String description;

    ComplianceActionType(String description) {
        this.description = description;
    }
}
