package com.bank.bms.compliance.enum_;

import lombok.Getter;

@Getter
public enum ComplianceRiskLevel {

    LOW("Low risk"),
    MEDIUM("Medium risk"),
    HIGH("High risk");

    private final String description;

    ComplianceRiskLevel(String description) {
        this.description = description;
    }
}
