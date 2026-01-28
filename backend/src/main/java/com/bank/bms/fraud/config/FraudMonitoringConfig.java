package com.bank.bms.fraud.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "fraud.monitoring")
public class FraudMonitoringConfig {

    private boolean highRiskUserMonitoringEnabled;
    private boolean repeatedFailureMonitoringEnabled;
    private int highRiskThreshold;
}
