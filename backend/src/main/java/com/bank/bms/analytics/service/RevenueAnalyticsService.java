package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.RevenueAnalyticsResponse;

public interface RevenueAnalyticsService {

    RevenueAnalyticsResponse getRevenueAnalytics(AnalyticsFilterRequest filter);
}
