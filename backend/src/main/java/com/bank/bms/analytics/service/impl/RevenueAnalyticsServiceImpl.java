package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.RevenueAnalyticsResponse;
import com.bank.bms.analytics.repository.RevenueAnalyticsRepository;
import com.bank.bms.analytics.service.RevenueAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RevenueAnalyticsServiceImpl implements RevenueAnalyticsService {

    private final RevenueAnalyticsRepository repository;

    @Override
    public RevenueAnalyticsResponse getRevenueAnalytics(AnalyticsFilterRequest filter) {

        double total = repository.revenueSplit()
                .stream()
                .mapToDouble(p -> p.getAmount())
                .sum();

        return RevenueAnalyticsResponse.builder()
                .totalRevenue(total)
                .interestIncome(total)
                .feeIncome(0.0)
                .build();
    }
}
