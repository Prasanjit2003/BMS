package com.bank.bms.notification.service;

import com.bank.bms.notification.entity.NotificationTemplate;
import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationType;

import java.util.Map;

public interface NotificationTemplateService {

    NotificationTemplate resolveTemplate(
            NotificationType type,
            NotificationChannel channel
    );

    String renderTemplate(
            String template,
            Map<String, Object> variables
    );
}
