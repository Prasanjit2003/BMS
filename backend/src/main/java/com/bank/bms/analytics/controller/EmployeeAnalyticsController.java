package com.bank.bms.analytics.controller;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.AccountAnalyticsResponse;
import com.bank.bms.analytics.dto.response.CustomerAnalyticsResponse;
import com.bank.bms.analytics.dto.response.TransactionAnalyticsResponse;
import com.bank.bms.analytics.service.AccountAnalyticsService;
import com.bank.bms.analytics.service.CustomerAnalyticsService;
import com.bank.bms.analytics.service.TransactionAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee/analytics")
@RequiredArgsConstructor
public class EmployeeAnalyticsController {

    private final CustomerAnalyticsService customerAnalyticsService;
    private final AccountAnalyticsService accountAnalyticsService;
    private final TransactionAnalyticsService transactionAnalyticsService;

    @PostMapping("/customers")
    public CustomerAnalyticsResponse customerAnalytics(
            @RequestBody AnalyticsFilterRequest filter
    ) {
        return customerAnalyticsService.getCustomerAnalytics(filter);
    }

    @PostMapping("/accounts")
    public AccountAnalyticsResponse accountAnalytics(
            @RequestBody AnalyticsFilterRequest filter
    ) {
        return accountAnalyticsService.getAccountAnalytics(filter);
    }

    @PostMapping("/transactions")
    public TransactionAnalyticsResponse transactionAnalytics(
            @RequestBody AnalyticsFilterRequest filter
    ) {
        return transactionAnalyticsService.getTransactionAnalytics(filter);
    }
}
