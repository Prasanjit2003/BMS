package com.bank.bms.kyc.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class KycEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KycEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(KycEventType eventType, Long userId, Long kycCaseId) {

        Map<String, Object> eventPayload = Map.of(
                "eventType", eventType.name(),
                "userId", userId,
                "kycCaseId", kycCaseId,
                "timestamp", LocalDateTime.now().toString()
        );

        kafkaTemplate.send("kyc-events", eventPayload);
    }
}
