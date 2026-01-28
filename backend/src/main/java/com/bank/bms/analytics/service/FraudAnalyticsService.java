package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.FraudAnalyticsResponse;

public interface FraudAnalyticsService {

    FraudAnalyticsResponse getFraudAnalytics(AnalyticsFilterRequest filter);
}
