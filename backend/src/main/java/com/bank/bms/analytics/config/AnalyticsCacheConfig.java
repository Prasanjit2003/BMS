package com.bank.bms.analytics.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "analytics.cache")
public class AnalyticsCacheConfig {

    private long dashboardTtlSeconds;
    private long reportTtlSeconds;
}
