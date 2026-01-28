package com.bank.bms.compliance.service.impl;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.PagedComplianceResponse;
import com.bank.bms.compliance.service.ComplianceQueryService;
import org.springframework.stereotype.Service;

@Service
public class ComplianceQueryServiceImpl<T> implements ComplianceQueryService<T> {

    @Override
    public PagedComplianceResponse<T> query(
            ComplianceFilterRequest filter,
            int page,
            int size
    ) {
        return PagedComplianceResponse.<T>builder()
                .page(page)
                .size(size)
                .totalElements(0)
                .totalPages(0)
                .data(null)
                .build();
    }
}
