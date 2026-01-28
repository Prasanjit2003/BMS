package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.TransactionAnalyticsResponse;
import com.bank.bms.analytics.repository.TransactionAnalyticsRepository;
import com.bank.bms.analytics.service.TransactionAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionAnalyticsServiceImpl implements TransactionAnalyticsService {

    private final TransactionAnalyticsRepository repository;

    @Override
    public TransactionAnalyticsResponse getTransactionAnalytics(AnalyticsFilterRequest filter) {

        var result = repository.transactionVolume(filter.getFromDate(), filter.getToDate());

        return TransactionAnalyticsResponse.builder()
                .transactionCount(result.getCount())
                .transactionAmount(result.getAmount())
                .build();
    }
}
