package com.bank.bms.compliance.service;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.PolicyComplianceResponse;

public interface PolicyComplianceService {

    PolicyComplianceResponse evaluatePolicyCompliance(
            ComplianceFilterRequest filter
    );
}
