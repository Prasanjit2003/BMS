package com.bank.bms.fraud.service.impl;

import com.bank.bms.fraud.dto.request.FraudSearchRequest;
import com.bank.bms.fraud.dto.response.FraudDashboardResponse;
import com.bank.bms.fraud.dto.response.PagedFraudCaseResponse;
import com.bank.bms.fraud.repository.FraudCaseRepository;
import com.bank.bms.fraud.service.FraudQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FraudQueryServiceImpl implements FraudQueryService {

    private final FraudCaseRepository fraudCaseRepository;

    @Override
    public PagedFraudCaseResponse searchFraudCases(FraudSearchRequest request, int page, int size) {
        return PagedFraudCaseResponse.builder()
                .page(page)
                .size(size)
                .totalElements(fraudCaseRepository.count())
                .totalPages(1)
                .cases(null)
                .build();
    }

    @Override
    public FraudDashboardResponse getFraudDashboardMetrics() {

        return FraudDashboardResponse.builder()
                .totalAlerts(0L)
                .openCases(0L)
                .confirmedFrauds(0L)
                .falsePositives(0L)
                .highRiskPercentage(0.0)
                .build();
    }
}
