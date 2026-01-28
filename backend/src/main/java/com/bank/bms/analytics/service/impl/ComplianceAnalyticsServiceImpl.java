package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.ComplianceReportResponse;
import com.bank.bms.analytics.repository.ComplianceAnalyticsRepository;
import com.bank.bms.analytics.service.ComplianceAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ComplianceAnalyticsServiceImpl implements ComplianceAnalyticsService {

    private final ComplianceAnalyticsRepository repository;

    @Override
    public ComplianceReportResponse getComplianceReport(AnalyticsFilterRequest filter) {

        var result = repository.overrideCount();

        return ComplianceReportResponse.builder()
                .totalAudits(result.getCount())
                .overrideActions(result.getCount())
                .build();
    }
}
