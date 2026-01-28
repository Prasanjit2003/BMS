package com.bank.bms.analytics.enum_;

import lombok.Getter;

@Getter
public enum DashboardType {

    ADMIN("Admin dashboard"),
    EMPLOYEE("Employee dashboard"),
    COMPLIANCE("Compliance dashboard");

    private final String description;

    DashboardType(String description) {
        this.description = description;
    }
}
