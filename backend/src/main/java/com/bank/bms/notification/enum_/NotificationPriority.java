package com.bank.bms.notification.enum_;

import lombok.Getter;

@Getter
public enum NotificationPriority {

    LOW(1, "Low priority"),
    MEDIUM(2, "Medium priority"),
    HIGH(3, "High priority"),
    CRITICAL(4, "Critical priority");

    private final int level;
    private final String description;

    NotificationPriority(int level, String description) {
        this.level = level;
        this.description = description;
    }
}
