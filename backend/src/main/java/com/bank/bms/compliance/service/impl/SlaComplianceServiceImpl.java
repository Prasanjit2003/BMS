package com.bank.bms.compliance.service.impl;

import com.bank.bms.compliance.dto.request.ComplianceFilterRequest;
import com.bank.bms.compliance.dto.response.SlaComplianceResponse;
import com.bank.bms.compliance.repository.SlaComplianceRepository;
import com.bank.bms.compliance.service.SlaComplianceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SlaComplianceServiceImpl implements SlaComplianceService {

    private final SlaComplianceRepository repository;

    @Override
    public SlaComplianceResponse evaluateSlaCompliance(ComplianceFilterRequest filter) {

        long breached = repository.breachedSlas()
                .stream()
                .mapToLong(p -> p.getBreachedCount())
                .sum();

        return SlaComplianceResponse.builder()
                .totalTracked(breached)
                .breachedCount(breached)
                .build();
    }
}
