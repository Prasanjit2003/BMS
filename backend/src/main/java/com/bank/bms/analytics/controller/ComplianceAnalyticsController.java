package com.bank.bms.analytics.controller;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.ComplianceReportResponse;
import com.bank.bms.analytics.service.ComplianceAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/compliance/analytics")
@RequiredArgsConstructor
public class ComplianceAnalyticsController {

    private final ComplianceAnalyticsService complianceAnalyticsService;

    @PostMapping("/report")
    public ComplianceReportResponse complianceReport(
            @RequestBody AnalyticsFilterRequest filter
    ) {
        return complianceAnalyticsService.getComplianceReport(filter);
    }
}
