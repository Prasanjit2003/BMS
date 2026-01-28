package com.bank.bms.analytics.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class AnalyticsEventConsumer {

    @KafkaListener(topics = {
            "transaction-events",
            "loan-events",
            "fraud-events",
            "account-events",
            "user-events"
    }, groupId = "analytics-group")
    public void consumeAnalyticsEvents(Map<String, Object> event) {

        String eventType = String.valueOf(event.get("eventType"));

        log.info("Analytics event consumed type={}", eventType);
    }
}
