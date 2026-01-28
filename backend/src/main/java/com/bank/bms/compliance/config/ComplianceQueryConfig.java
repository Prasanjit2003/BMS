package com.bank.bms.compliance.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "compliance.query")
public class ComplianceQueryConfig {

    private int defaultPageSize;
    private int maxPageSize;
    private int maxDateRangeDays;
}
