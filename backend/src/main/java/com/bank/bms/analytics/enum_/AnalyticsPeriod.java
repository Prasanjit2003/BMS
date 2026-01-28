package com.bank.bms.analytics.enum_;

import lombok.Getter;

@Getter
public enum AnalyticsPeriod {

    DAILY("Daily"),
    WEEKLY("Weekly"),
    MONTHLY("Monthly"),
    YEARLY("Yearly");

    private final String description;

    AnalyticsPeriod(String description) {
        this.description = description;
    }
}
