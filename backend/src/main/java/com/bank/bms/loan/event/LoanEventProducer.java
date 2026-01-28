package com.bank.bms.loan.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class LoanEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public LoanEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(
            LoanEventType eventType,
            Long loanId,
            Long userId,
            String loanNumber
    ) {

        Map<String, Object> payload = Map.of(
                "eventType", eventType.name(),
                "loanId", loanId,
                "userId", userId,
                "loanNumber", loanNumber,
                "timestamp", LocalDateTime.now().toString()
        );

        kafkaTemplate.send("loan-events", payload);
    }
}
