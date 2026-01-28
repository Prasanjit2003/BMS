package com.bank.bms.analytics.enum_;

import lombok.Getter;

@Getter
public enum ReportFormat {

    CSV("CSV"),
    EXCEL("Excel"),
    PDF("PDF");

    private final String description;

    ReportFormat(String description) {
        this.description = description;
    }
}
