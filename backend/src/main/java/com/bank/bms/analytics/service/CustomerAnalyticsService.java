package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.CustomerAnalyticsResponse;

public interface CustomerAnalyticsService {

    CustomerAnalyticsResponse getCustomerAnalytics(AnalyticsFilterRequest filter);
}
