package com.bank.bms.compliance.enum_;

import lombok.Getter;

@Getter
public enum ComplianceSeverity {

    LOW("Low"),
    MEDIUM("Medium"),
    HIGH("High"),
    CRITICAL("Critical");

    private final String description;

    ComplianceSeverity(String description) {
        this.description = description;
    }
}
