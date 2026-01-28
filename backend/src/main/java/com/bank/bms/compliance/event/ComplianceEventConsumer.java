package com.bank.bms.compliance.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class ComplianceEventConsumer {

    @KafkaListener(
            topics = {
                    "transaction-events",
                    "loan-events",
                    "fraud-events",
                    "kyc-events",
                    "account-events"
            },
            groupId = "compliance-group"
    )
    public void consume(Map<String, Object> event) {

        String eventType = String.valueOf(event.get("eventType"));
        String referenceId = String.valueOf(event.get("referenceId"));

        log.info(
                "Compliance event received type={} referenceId={}",
                eventType,
                referenceId
        );
    }
}
