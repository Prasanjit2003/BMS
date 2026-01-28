package com.bank.bms.fraud.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "fraud.rules")
public class FraudRuleConfig {

    private int transactionAmountThreshold;
    private int dailyTransactionCountLimit;
    private int loginAttemptLimit;
    private boolean geoLocationCheckEnabled;
    private boolean deviceFingerprintCheckEnabled;
}
