package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.LoanAnalyticsResponse;

public interface LoanAnalyticsService {

    LoanAnalyticsResponse getLoanAnalytics(AnalyticsFilterRequest filter);
}
