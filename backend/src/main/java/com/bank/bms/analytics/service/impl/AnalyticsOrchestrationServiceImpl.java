package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.DashboardRequest;
import com.bank.bms.analytics.dto.response.DashboardMetricResponse;
import com.bank.bms.analytics.enum_.DashboardType;
import com.bank.bms.analytics.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnalyticsOrchestrationServiceImpl implements AnalyticsOrchestrationService {

    private final CustomerAnalyticsService customerAnalyticsService;
    private final AccountAnalyticsService accountAnalyticsService;
    private final TransactionAnalyticsService transactionAnalyticsService;
    private final LoanAnalyticsService loanAnalyticsService;
    private final FraudAnalyticsService fraudAnalyticsService;
    private final RevenueAnalyticsService revenueAnalyticsService;
    private final ComplianceAnalyticsService complianceAnalyticsService;

    @Override
    public List<DashboardMetricResponse> loadDashboard(DashboardRequest request) {

        if (request.getDashboardType() == DashboardType.ADMIN) {
            return List.of(
                    DashboardMetricResponse.builder().metric("CUSTOMERS").value(customerAnalyticsService.getCustomerAnalytics(null).getTotalCustomers()).build(),
                    DashboardMetricResponse.builder().metric("ACCOUNTS").value(accountAnalyticsService.getAccountAnalytics(null).getTotalAccounts()).build(),
                    DashboardMetricResponse.builder().metric("REVENUE").value(revenueAnalyticsService.getRevenueAnalytics(null).getTotalRevenue()).build(),
                    DashboardMetricResponse.builder().metric("FRAUD_CASES").value(fraudAnalyticsService.getFraudAnalytics(null).getTotalFraudCases()).build()
            );
        }

        if (request.getDashboardType() == DashboardType.COMPLIANCE) {
            return List.of(
                    DashboardMetricResponse.builder().metric("AUDITS").value(complianceAnalyticsService.getComplianceReport(null).getTotalAudits()).build(),
                    DashboardMetricResponse.builder().metric("OVERRIDES").value(complianceAnalyticsService.getComplianceReport(null).getOverrideActions()).build()
            );
        }

        return List.of(
                DashboardMetricResponse.builder().metric("TRANSACTIONS").value(transactionAnalyticsService.getTransactionAnalytics(null).getTransactionCount()).build(),
                DashboardMetricResponse.builder().metric("LOANS").value(loanAnalyticsService.getLoanAnalytics(null).getTotalLoans()).build()
        );
    }
}
