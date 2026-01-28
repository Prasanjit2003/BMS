package com.bank.bms.compliance.service.impl;

import com.bank.bms.compliance.dto.response.ComplianceScorecardResponse;
import com.bank.bms.compliance.enum_.ComplianceRiskLevel;
import com.bank.bms.compliance.service.ComplianceScorecardService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplianceScorecardServiceImpl implements ComplianceScorecardService {

    @Override
    public List<ComplianceScorecardResponse> generateScorecards() {

        return List.of(
                ComplianceScorecardResponse.builder()
                        .entityType("SYSTEM")
                        .entityId(0L)
                        .score(92.0)
                        .riskLevel(ComplianceRiskLevel.LOW)
                        .build()
        );
    }
}
