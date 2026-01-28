package com.bank.bms.compliance.service;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.PagedComplianceResponse;

public interface ComplianceQueryService<T> {

    PagedComplianceResponse<T> query(
            ComplianceFilterRequest filter,
            int page,
            int size
    );
}
