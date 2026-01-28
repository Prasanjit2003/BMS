package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.request.TimeSeriesRequest;
import com.bank.bms.analytics.dto.response.TimeSeriesResponse;

import java.util.List;

public interface TimeSeriesAnalyticsService {

    List<TimeSeriesResponse> generateTimeSeries(
            AnalyticsFilterRequest filter,
            TimeSeriesRequest request
    );
}
