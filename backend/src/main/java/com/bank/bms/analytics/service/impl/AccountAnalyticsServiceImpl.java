package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.AccountAnalyticsResponse;
import com.bank.bms.analytics.repository.AccountAnalyticsRepository;
import com.bank.bms.analytics.service.AccountAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountAnalyticsServiceImpl implements AccountAnalyticsService {

    private final AccountAnalyticsRepository repository;

    @Override
    public AccountAnalyticsResponse getAccountAnalytics(AnalyticsFilterRequest filter) {

        var result = repository.totalAccountsAndBalance();

        return AccountAnalyticsResponse.builder()
                .totalAccounts(result.getCount())
                .totalBalance(result.getAmount())
                .dominantAccountType("SAVINGS")
                .build();
    }
}
