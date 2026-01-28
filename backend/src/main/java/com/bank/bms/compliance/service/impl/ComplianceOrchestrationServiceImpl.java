package com.bank.bms.compliance.service.impl;

import com.bank.bms.compliance.dto.request.ComplianceDashboardRequest;
import com.bank.bms.compliance.dto.response.ComplianceDashboardResponse;
import com.bank.bms.compliance.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ComplianceOrchestrationServiceImpl implements ComplianceOrchestrationService {

    private final MakerCheckerComplianceService makerCheckerComplianceService;
    private final PolicyComplianceService policyComplianceService;
    private final ExceptionComplianceService exceptionComplianceService;
    private final SlaComplianceService slaComplianceService;

    @Override
    public ComplianceDashboardResponse loadDashboard(ComplianceDashboardRequest request) {

        var makerChecker = makerCheckerComplianceService.evaluateMakerCheckerCompliance(null);
        var policy = policyComplianceService.evaluatePolicyCompliance(null);
        var exceptionData = exceptionComplianceService.evaluateExceptions(null);
        var sla = slaComplianceService.evaluateSlaCompliance(null);

        long total = makerChecker.getTotalActions() + policy.getTotalPoliciesChecked();
        long nonCompliant = policy.getViolations();
        long exceptions = exceptionData.getTotalExceptions();

        return ComplianceDashboardResponse.builder()
                .totalRecords(total)
                .compliantCount(total - nonCompliant - exceptions)
                .nonCompliantCount(nonCompliant)
                .exceptionCount(exceptions)
                .build();
    }
}
