package com.bank.bms.notification.enum_;

import lombok.Getter;

@Getter
public enum NotificationStatus {

    PENDING("Pending delivery"),
    SENT("Successfully sent"),
    FAILED("Delivery failed"),
    RETRIED("Retried delivery");

    private final String description;

    NotificationStatus(String description) {
        this.description = description;
    }
}
