package com.bank.bms.compliance.service;

import com.bank.bms.compliance.dto.request.ComplianceDashboardRequest;
import com.bank.bms.compliance.dto.response.ComplianceDashboardResponse;

public interface ComplianceOrchestrationService {

    ComplianceDashboardResponse loadDashboard(ComplianceDashboardRequest request);
}
