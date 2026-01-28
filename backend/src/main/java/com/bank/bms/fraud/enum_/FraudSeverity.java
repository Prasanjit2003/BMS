package com.bank.bms.fraud.enum_;

import lombok.Getter;

@Getter
public enum FraudSeverity {

    LOW(1, "Low risk fraud"),
    MEDIUM(2, "Medium risk fraud"),
    HIGH(3, "High risk fraud"),
    CRITICAL(4, "Critical risk fraud");

    private final int level;
    private final String description;

    FraudSeverity(int level, String description) {
        this.level = level;
        this.description = description;
    }
}
