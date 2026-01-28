package com.bank.bms.analytics.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class PublicAnalyticsSummaryResponse {

    private long totalCustomers;

    private long totalAccounts;
    private BigDecimal totalAccountBalance;

    private long totalTransactions;
    private BigDecimal totalTransactionAmount;

    private long fraudCases;

    private long complianceOverrides;
}
