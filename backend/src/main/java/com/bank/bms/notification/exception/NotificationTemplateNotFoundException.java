package com.bank.bms.notification.exception;

public class NotificationTemplateNotFoundException extends RuntimeException {

    public NotificationTemplateNotFoundException(String templateKey) {
        super("Notification template not found: " + templateKey);
    }
}
