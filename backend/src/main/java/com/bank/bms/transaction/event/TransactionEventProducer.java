package com.bank.bms.transaction.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class TransactionEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public TransactionEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(
            TransactionEventType eventType,
            Long transactionId,
            String referenceNumber,
            Long fromAccountId,
            Long toAccountId
    ) {

        Map<String, Object> payload = Map.of(
                "eventType", eventType.name(),
                "transactionId", transactionId,
                "referenceNumber", referenceNumber,
                "fromAccountId", fromAccountId,
                "toAccountId", toAccountId,
                "timestamp", LocalDateTime.now().toString()
        );

        kafkaTemplate.send("transaction-events", payload);
    }
}
