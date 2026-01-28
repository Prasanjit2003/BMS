package com.bank.bms.notification.enum_;

import lombok.Getter;

@Getter
public enum NotificationChannel {

    EMAIL("Email channel"),
    SMS("SMS channel");

    private final String description;

    NotificationChannel(String description) {
        this.description = description;
    }
}
