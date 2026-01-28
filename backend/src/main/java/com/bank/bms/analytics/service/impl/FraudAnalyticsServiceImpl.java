package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.FraudAnalyticsResponse;
import com.bank.bms.analytics.repository.FraudAnalyticsRepository;
import com.bank.bms.analytics.service.FraudAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FraudAnalyticsServiceImpl implements FraudAnalyticsService {

    private final FraudAnalyticsRepository repository;

    @Override
    public FraudAnalyticsResponse getFraudAnalytics(AnalyticsFilterRequest filter) {

        long total = repository.fraudRiskDistribution()
                .stream()
                .mapToLong(p -> p.getCount())
                .sum();

        return FraudAnalyticsResponse.builder()
                .totalFraudCases(total)
                .confirmedFrauds(total)
                .fraudRate(0.0)
                .build();
    }
}
