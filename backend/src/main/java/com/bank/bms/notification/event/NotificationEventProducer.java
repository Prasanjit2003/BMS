package com.bank.bms.notification.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationEventProducer {

    private static final String NOTIFICATION_TOPIC = "notification-events";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishEvent(
            NotificationEventType eventType,
            Long userId,
            Long notificationId,
            Map<String, Object> payload
    ) {

        Map<String, Object> event = new HashMap<>();
        event.put("eventType", eventType.name());
        event.put("description", eventType.getDescription());
        event.put("userId", userId);
        event.put("notificationId", notificationId);
        event.put("payload", payload);
        event.put("eventTime", LocalDateTime.now());

        kafkaTemplate.send(NOTIFICATION_TOPIC, notificationId.toString(), event);

        log.info(
                "Notification event published | type={} | notificationId={}",
                eventType.name(),
                notificationId
        );
    }
}
