package com.bank.bms.compliance.controller;

import com.bank.bms.compliance.dto.request.ComplianceDashboardRequest;
import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.*;
import com.bank.bms.compliance.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compliance/dashboard")
@RequiredArgsConstructor
public class ComplianceDashboardController {

    private final ComplianceOrchestrationService orchestrationService;
    private final ComplianceScorecardService complianceScorecardService;
    private final ComplianceRiskService complianceRiskService;
    private final MakerCheckerComplianceService makerCheckerComplianceService;

    @PostMapping
    public ComplianceDashboardResponse loadDashboard(
            @RequestBody ComplianceDashboardRequest request
    ) {
        return orchestrationService.loadDashboard(request);
    }

    @PostMapping("/scorecards")
    public List<ComplianceScorecardResponse> scorecards() {
        return complianceScorecardService.generateScorecards();
    }

    @PostMapping("/risk-indicators")
    public List<ComplianceRiskIndicatorResponse> riskIndicators(
            @RequestBody ComplianceFilterRequest filter
    ) {
        return complianceRiskService.evaluateRiskIndicators(filter);
    }

    @PostMapping("/maker-checker")
    public MakerCheckerComplianceResponse makerChecker(
            @RequestBody ComplianceFilterRequest filter
    ) {
        return makerCheckerComplianceService.evaluateMakerCheckerCompliance(filter);
    }
}
