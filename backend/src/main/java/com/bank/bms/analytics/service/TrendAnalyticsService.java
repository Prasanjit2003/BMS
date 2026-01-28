package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.TrendComparisonRequest;
import com.bank.bms.analytics.dto.response.TrendComparisonResponse;

public interface TrendAnalyticsService {

    TrendComparisonResponse compareTrend(TrendComparisonRequest request);
}
