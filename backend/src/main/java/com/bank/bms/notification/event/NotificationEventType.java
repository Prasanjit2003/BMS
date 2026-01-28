package com.bank.bms.notification.event;

import lombok.Getter;

@Getter
public enum NotificationEventType {

    NOTIFICATION_CREATED("Notification created"),
    NOTIFICATION_SENT("Notification sent"),
    NOTIFICATION_FAILED("Notification failed"),
    NOTIFICATION_RETRIED("Notification retried");

    private final String description;

    NotificationEventType(String description) {
        this.description = description;
    }
}
