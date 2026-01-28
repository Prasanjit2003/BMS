package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.DashboardRequest;
import com.bank.bms.analytics.dto.response.DashboardMetricResponse;

import java.util.List;

public interface AnalyticsOrchestrationService {
	
	List<DashboardMetricResponse> loadDashboard(DashboardRequest request);
}
