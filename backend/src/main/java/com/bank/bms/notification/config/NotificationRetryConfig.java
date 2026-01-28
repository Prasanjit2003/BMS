package com.bank.bms.notification.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "notification.retry")
public class NotificationRetryConfig {

    private int maxAttempts;
    private long initialDelayMs;
    private long backoffMultiplier;
}
