package com.bank.bms.notification.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "notification.sms")
public class SmsProviderConfig {

    private String provider;
    private String apiKey;
    private String apiSecret;
    private String senderId;
    private String region;
}
