package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.LoanAnalyticsResponse;
import com.bank.bms.analytics.repository.LoanAnalyticsRepository;
import com.bank.bms.analytics.service.LoanAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoanAnalyticsServiceImpl implements LoanAnalyticsService {

    private final LoanAnalyticsRepository repository;

    @Override
    public LoanAnalyticsResponse getLoanAnalytics(AnalyticsFilterRequest filter) {

        var result = repository.loanPortfolioSize();

        return LoanAnalyticsResponse.builder()
                .totalLoans(result.getCount())
                .totalDisbursedAmount(result.getAmount())
                .npaRate(0.0)
                .build();
    }
}
