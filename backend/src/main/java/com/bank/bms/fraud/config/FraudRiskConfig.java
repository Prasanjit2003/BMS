package com.bank.bms.fraud.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "fraud.risk")
public class FraudRiskConfig {

    private int amountWeight;
    private int velocityWeight;
    private int deviceWeight;
    private int geoWeight;

    private int lowRiskUpperBound;
    private int mediumRiskUpperBound;
}
