package com.bank.bms.compliance.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "compliance.feature")
public class ComplianceFeatureToggleConfig {

    private boolean dashboardEnabled;
    private boolean scorecardEnabled;
    private boolean exportEnabled;
}
