package com.bank.bms.compliance.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "compliance.cache")
public class ComplianceCacheConfig {

    private long dashboardTtlSeconds;
    private long scorecardTtlSeconds;
    private long reportTtlSeconds;
}
