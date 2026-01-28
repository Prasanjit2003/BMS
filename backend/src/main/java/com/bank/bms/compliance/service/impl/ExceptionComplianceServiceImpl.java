package com.bank.bms.compliance.service.impl;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.ExceptionComplianceResponse;
import com.bank.bms.compliance.repository.ExceptionComplianceRepository;
import com.bank.bms.compliance.service.ExceptionComplianceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExceptionComplianceServiceImpl implements ExceptionComplianceService {

    private final ExceptionComplianceRepository repository;

    @Override
    public ExceptionComplianceResponse evaluateExceptions(ComplianceFilterRequest filter) {

        var distribution = repository.overrideDistribution();

        long total = distribution.stream().mapToLong(d -> d.getCount()).sum();

        String common = distribution.stream()
                .max((a, b) -> Long.compare(a.getCount(), b.getCount()))
                .map(d -> d.getAction())
                .orElse("NONE");

        return ExceptionComplianceResponse.builder()
                .totalExceptions(total)
                .mostCommonException(common)
                .build();
    }
}
