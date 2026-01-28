package com.bank.bms.compliance.service;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.MakerCheckerComplianceResponse;

public interface MakerCheckerComplianceService {

    MakerCheckerComplianceResponse evaluateMakerCheckerCompliance(
            ComplianceFilterRequest filter
    );
}
