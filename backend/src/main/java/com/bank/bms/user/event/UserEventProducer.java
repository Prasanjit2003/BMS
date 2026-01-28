package com.bank.bms.user.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserEventProducer {

    private final KafkaTemplate<String, Object> kafka;

    public UserEventProducer(KafkaTemplate<String, Object> kafka) {
        this.kafka = kafka;
    }

    public void publish(UserEventType type, Long userId) {
        kafka.send("user-events", type.name() + ":" + userId);
    }
}
