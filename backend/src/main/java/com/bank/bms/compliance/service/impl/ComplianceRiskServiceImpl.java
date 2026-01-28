package com.bank.bms.compliance.service.impl;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.ComplianceRiskIndicatorResponse;
import com.bank.bms.compliance.repository.ComplianceRiskRepository;
import com.bank.bms.compliance.service.ComplianceRiskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComplianceRiskServiceImpl implements ComplianceRiskService {

    private final ComplianceRiskRepository repository;

    @Override
    public List<ComplianceRiskIndicatorResponse> evaluateRiskIndicators(ComplianceFilterRequest filter) {

        return repository.riskDistribution()
                .stream()
                .map(p -> ComplianceRiskIndicatorResponse.builder()
                        .riskLevel(p.getRiskLevel())
                        .count(p.getCount())
                        .build()
                )
                .toList();
    }
}
