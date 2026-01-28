package com.bank.bms.fraud.event;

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
public class FraudEventProducer {

    private static final String FRAUD_TOPIC = "fraud-events";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishEvent(
            FraudEventType eventType,
            Long userId,
            String referenceId,
            Map<String, Object> payload
    ) {

        Map<String, Object> event = new HashMap<>();
        event.put("eventType", eventType.name());
        event.put("description", eventType.getDescription());
        event.put("userId", userId);
        event.put("referenceId", referenceId);
        event.put("payload", payload);
        event.put("eventTime", LocalDateTime.now());

        kafkaTemplate.send(FRAUD_TOPIC, referenceId, event);

        log.info(
                "Fraud event published | type={} | userId={} | referenceId={}",
                eventType.name(),
                userId,
                referenceId
        );
    }
}
