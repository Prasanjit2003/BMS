package com.bank.bms.compliance.service;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.SlaComplianceResponse;

public interface SlaComplianceService {

    SlaComplianceResponse evaluateSlaCompliance(
            ComplianceFilterRequest filter
    );
}
