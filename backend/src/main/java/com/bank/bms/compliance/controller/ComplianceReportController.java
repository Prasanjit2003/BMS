package com.bank.bms.compliance.controller;

import com.bank.bms.compliance.dto.request.ComplianceExportRequest;
import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.request.ComplianceReportRequest;
import com.bank.bms.compliance.dto.response.ComplianceReportResponse;
import com.bank.bms.compliance.dto.response.PagedComplianceResponse;
import com.bank.bms.compliance.service.ComplianceExportService;
import com.bank.bms.compliance.service.ComplianceQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/compliance/reports")
@RequiredArgsConstructor
public class ComplianceReportController {

    private final ComplianceQueryService<ComplianceReportResponse> complianceQueryService;
    private final ComplianceExportService complianceExportService;

    @PostMapping
    public PagedComplianceResponse<ComplianceReportResponse> reports(
            @RequestBody ComplianceFilterRequest filter,
            @RequestParam int page,
            @RequestParam int size
    ) {
        return complianceQueryService.query(filter, page, size);
    }

    @PostMapping("/export")
    public byte[] export(
            @RequestBody ComplianceExportRequest request
    ) {
        return complianceExportService.exportComplianceReport(request);
    }
}
