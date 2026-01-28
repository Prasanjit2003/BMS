package com.bank.bms.account.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class AccountEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public AccountEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(AccountEventType eventType, Long accountId, Long userId) {

        Map<String, Object> payload = Map.of(
                "eventType", eventType.name(),
                "accountId", accountId,
                "userId", userId,
                "timestamp", LocalDateTime.now().toString()
        );

        kafkaTemplate.send("account-events", payload);
    }
}
