package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.ComplianceReportResponse;

public interface ComplianceAnalyticsService {

    ComplianceReportResponse getComplianceReport(AnalyticsFilterRequest filter);
}
