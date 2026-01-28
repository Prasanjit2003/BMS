package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.AccountAnalyticsResponse;

public interface AccountAnalyticsService {

    AccountAnalyticsResponse getAccountAnalytics(AnalyticsFilterRequest filter);
}
