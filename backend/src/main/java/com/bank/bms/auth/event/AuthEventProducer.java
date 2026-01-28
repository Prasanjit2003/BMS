package com.bank.bms.auth.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class AuthEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public AuthEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(AuthEventType type, Long userId, String message) {
        Map<String, Object> event = Map.of(
                "eventType", type.name(),
                "userId", userId,
                "message", message,
                "timestamp", LocalDateTime.now().toString()
        );

        kafkaTemplate.send("auth-events", event);
    }
}
