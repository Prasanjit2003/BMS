package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.TransactionAnalyticsResponse;

public interface TransactionAnalyticsService {

    TransactionAnalyticsResponse getTransactionAnalytics(AnalyticsFilterRequest filter);
}
