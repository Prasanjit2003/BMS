package com.bank.bms.compliance.service.impl;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.MakerCheckerComplianceResponse;
import com.bank.bms.compliance.repository.ExceptionComplianceRepository;
import com.bank.bms.compliance.service.MakerCheckerComplianceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MakerCheckerComplianceServiceImpl implements MakerCheckerComplianceService {

    private final ExceptionComplianceRepository repository;

    @Override
    public MakerCheckerComplianceResponse evaluateMakerCheckerCompliance(ComplianceFilterRequest filter) {

        var distribution = repository.overrideDistribution();

        long overrides = distribution.stream()
                .filter(d -> "OVERRIDE".equals(d.getAction()))
                .mapToLong(d -> d.getCount())
                .sum();

        long bypass = distribution.stream()
                .filter(d -> "BYPASS".equals(d.getAction()))
                .mapToLong(d -> d.getCount())
                .sum();

        return MakerCheckerComplianceResponse.builder()
                .totalActions(overrides + bypass)
                .overrideCount(overrides)
                .bypassCount(bypass)
                .build();
    }
}
