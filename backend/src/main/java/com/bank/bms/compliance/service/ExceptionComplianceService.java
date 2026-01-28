package com.bank.bms.compliance.service;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.ExceptionComplianceResponse;

public interface ExceptionComplianceService {

    ExceptionComplianceResponse evaluateExceptions(
            ComplianceFilterRequest filter
    );
}
