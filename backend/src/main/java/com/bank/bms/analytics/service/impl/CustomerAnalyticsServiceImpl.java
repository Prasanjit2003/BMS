package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.CustomerAnalyticsResponse;
import com.bank.bms.analytics.repository.CustomerAnalyticsRepository;
import com.bank.bms.analytics.service.CustomerAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerAnalyticsServiceImpl implements CustomerAnalyticsService {

    private final CustomerAnalyticsRepository repository;

    @Override
    public CustomerAnalyticsResponse getCustomerAnalytics(AnalyticsFilterRequest filter) {

        var result = repository.countNewCustomers(filter.getFromDate(), filter.getToDate());

        return CustomerAnalyticsResponse.builder()
                .totalCustomers(result.getCount())
                .newCustomers(result.getCount())
                .growthRate(0.0)
                .build();
    }
}
