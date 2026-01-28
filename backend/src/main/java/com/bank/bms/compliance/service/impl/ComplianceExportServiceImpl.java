package com.bank.bms.compliance.service.impl;

import com.bank.bms.compliance.dto.request.ComplianceExportRequest;
import com.bank.bms.compliance.service.ComplianceExportService;
import org.springframework.stereotype.Service;

@Service
public class ComplianceExportServiceImpl implements ComplianceExportService {

    @Override
    public byte[] exportComplianceReport(ComplianceExportRequest request) {
        return new byte[0];
    }
}
