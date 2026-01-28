package com.bank.bms.notification.service.impl;

import com.bank.bms.notification.entity.NotificationTemplate;
import com.bank.bms.notification.exception.NotificationTemplateNotFoundException;
import com.bank.bms.notification.repository.NotificationTemplateRepository;
import com.bank.bms.notification.service.NotificationTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class NotificationTemplateServiceImpl implements NotificationTemplateService {

    private final NotificationTemplateRepository notificationTemplateRepository;

    @Override
    public NotificationTemplate resolveTemplate(
            com.bank.bms.notification.enum_.NotificationType type,
            com.bank.bms.notification.enum_.NotificationChannel channel
    ) {
        return notificationTemplateRepository
                .findByTypeAndChannelAndActiveTrue(type, channel)
                .orElseThrow(() -> new NotificationTemplateNotFoundException(type.name()));
    }

    @Override
    public String renderTemplate(String template, Map<String, Object> variables) {

        String rendered = template;

        if (variables != null) {
            for (Map.Entry<String, Object> entry : variables.entrySet()) {
                rendered = rendered.replace(
                        "{{" + entry.getKey() + "}}",
                        String.valueOf(entry.getValue())
                );
            }
        }

        return rendered;
    }
}
