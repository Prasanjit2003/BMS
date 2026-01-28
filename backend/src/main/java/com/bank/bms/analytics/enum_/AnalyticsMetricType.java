package com.bank.bms.analytics.enum_;

import lombok.Getter;

@Getter
public enum AnalyticsMetricType {

    COUNT("Count"),
    AMOUNT("Amount"),
    RATE("Rate"),
    PERCENTAGE("Percentage");

    private final String description;

    AnalyticsMetricType(String description) {
        this.description = description;
    }
}
