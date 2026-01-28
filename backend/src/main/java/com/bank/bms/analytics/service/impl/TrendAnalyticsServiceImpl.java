package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.TrendComparisonRequest;
import com.bank.bms.analytics.dto.response.TrendComparisonResponse;
import com.bank.bms.analytics.repository.TransactionAnalyticsRepository;
import com.bank.bms.analytics.service.TrendAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrendAnalyticsServiceImpl implements TrendAnalyticsService {

    private final TransactionAnalyticsRepository transactionAnalyticsRepository;

    @Override
    public TrendComparisonResponse compareTrend(TrendComparisonRequest request) {

        var current = transactionAnalyticsRepository.transactionVolume(
                request.getCurrentFromDate(),
                request.getCurrentToDate()
        );

        var previous = transactionAnalyticsRepository.transactionVolume(
                request.getPreviousFromDate(),
                request.getPreviousToDate()
        );

        double change = current.getAmount() - previous.getAmount();
        double percentage = previous.getAmount() == 0 ? 0 : (change / previous.getAmount()) * 100;

        return TrendComparisonResponse.builder()
                .currentValue(current.getAmount())
                .previousValue(previous.getAmount())
                .changeValue(change)
                .changePercentage(percentage)
                .build();
    }
}
