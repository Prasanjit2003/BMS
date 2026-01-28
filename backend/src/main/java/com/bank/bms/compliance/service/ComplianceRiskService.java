package com.bank.bms.compliance.service;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.ComplianceRiskIndicatorResponse;

import java.util.List;

public interface ComplianceRiskService {

    List<ComplianceRiskIndicatorResponse> evaluateRiskIndicators(
            ComplianceFilterRequest filter
    );
}
