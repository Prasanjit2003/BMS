package com.bank.bms.compliance.service.impl;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.PolicyComplianceResponse;
import com.bank.bms.compliance.repository.PolicyComplianceRepository;
import com.bank.bms.compliance.service.PolicyComplianceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PolicyComplianceServiceImpl implements PolicyComplianceService {

    private final PolicyComplianceRepository repository;

    @Override
    public PolicyComplianceResponse evaluatePolicyCompliance(ComplianceFilterRequest filter) {

        var violations = repository.nonCompliantCount();

        return PolicyComplianceResponse.builder()
                .totalPoliciesChecked(violations.getCount())
                .violations(violations.getCount())
                .build();
    }
}
