package com.bank.bms.compliance.enum_;

import lombok.Getter;

@Getter
public enum ComplianceReportType {

    INTERNAL("Internal"),
    REGULATORY("Regulatory");

    private final String description;

    ComplianceReportType(String description) {
        this.description = description;
    }
}
