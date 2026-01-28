package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.request.TimeSeriesRequest;
import com.bank.bms.analytics.dto.response.TimeSeriesResponse;
import com.bank.bms.analytics.repository.TransactionAnalyticsRepository;
import com.bank.bms.analytics.service.TimeSeriesAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TimeSeriesAnalyticsServiceImpl implements TimeSeriesAnalyticsService {

    private final TransactionAnalyticsRepository transactionAnalyticsRepository;

    @Override
    public List<TimeSeriesResponse> generateTimeSeries(
            AnalyticsFilterRequest filter,
            TimeSeriesRequest request
    ) {
        return transactionAnalyticsRepository
                .transactionTrend(filter.getFromDate(), filter.getToDate())
                .stream()
                .map(p -> TimeSeriesResponse.builder().period(p.getPeriod()).value(p.getValue()).build())
                .toList();
    }
}
