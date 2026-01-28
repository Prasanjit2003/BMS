package com.bank.bms.compliance.service;

import com.bank.bms.compliance.dto.request.ComplianceExportRequest;

public interface ComplianceExportService {

    byte[] exportComplianceReport(ComplianceExportRequest request);
}
