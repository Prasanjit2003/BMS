package com.bank.bms.notification.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "notification.feature")
public class NotificationFeatureToggleConfig {

    private boolean emailEnabled;
    private boolean smsEnabled;
    private boolean retryEnabled;
    private boolean auditEnabled;
}
