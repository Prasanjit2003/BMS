package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.response.PublicAnalyticsSummaryResponse;
import com.bank.bms.analytics.projection.CountAmountProjection;
import com.bank.bms.analytics.repository.*;
import com.bank.bms.analytics.service.PublicAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PublicAnalyticsServiceImpl implements PublicAnalyticsService {

    private final CustomerAnalyticsRepository customerRepo;
    private final AccountAnalyticsRepository accountRepo;
    private final TransactionAnalyticsRepository transactionRepo;
    private final FraudAnalyticsRepository fraudRepo;
    private final ComplianceAnalyticsRepository complianceRepo;

    @Override
    public PublicAnalyticsSummaryResponse getPublicSummary() {

        CountAmountProjection customers =
                customerRepo.countNewCustomers(
                        LocalDate.of(2000, 1, 1),
                        LocalDate.now()
                );

        CountAmountProjection accounts =
                accountRepo.totalAccountsAndBalance();

        CountAmountProjection transactions =
                transactionRepo.transactionVolume(
                        LocalDate.of(2000, 1, 1),
                        LocalDate.now()
                );

        long fraudCount =
                fraudRepo.fraudRiskDistribution()
                        .stream()
                        .mapToLong(r -> r.getCount())
                        .sum();

        long overrideCount =
                complianceRepo.overrideCount() != null
                        ? complianceRepo.overrideCount().getCount()
                        : 0L;

        BigDecimal accountBalance =
                accounts != null && accounts.getAmount() != null
                        ? BigDecimal.valueOf(accounts.getAmount())
                        : BigDecimal.ZERO;

        BigDecimal transactionAmount =
                transactions != null && transactions.getAmount() != null
                        ? BigDecimal.valueOf(transactions.getAmount())
                        : BigDecimal.ZERO;


        return PublicAnalyticsSummaryResponse.builder()
                .totalCustomers(customers != null ? customers.getCount() : 0L)
                .totalAccounts(accounts != null ? accounts.getCount() : 0L)
                .totalAccountBalance(accountBalance)
                .totalTransactions(transactions != null ? transactions.getCount() : 0L)
                .totalTransactionAmount(transactionAmount)
                .fraudCases(fraudCount)
                .complianceOverrides(overrideCount)
                .build();
    }
}
