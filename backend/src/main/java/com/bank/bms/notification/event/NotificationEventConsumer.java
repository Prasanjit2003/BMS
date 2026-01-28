package com.bank.bms.notification.event;

import com.bank.bms.notification.dto.request.SendNotificationRequest;
import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationPriority;
import com.bank.bms.notification.enum_.NotificationTriggerSource;
import com.bank.bms.notification.enum_.NotificationType;
import com.bank.bms.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class NotificationEventConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "fraud-events", groupId = "notification-group")
    public void consumeFraudEvents(Map<String, Object> event) {

        SendNotificationRequest request = SendNotificationRequest.builder()
                .userId(Long.valueOf(event.get("userId").toString()))
                .type(NotificationType.FRAUD_ALERT)
                .channel(NotificationChannel.EMAIL)
                .priority(NotificationPriority.HIGH)
                .triggerSource(NotificationTriggerSource.FRAUD)
                .referenceId(event.get("referenceId").toString())
                .build();

        notificationService.sendNotification(request);
    }
}
