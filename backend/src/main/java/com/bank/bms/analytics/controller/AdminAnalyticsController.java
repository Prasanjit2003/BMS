package com.bank.bms.analytics.controller;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.request.DashboardRequest;
import com.bank.bms.analytics.dto.request.TimeSeriesRequest;
import com.bank.bms.analytics.dto.request.TrendComparisonRequest;
import com.bank.bms.analytics.dto.response.*;
import com.bank.bms.analytics.enum_.AnalyticsMetricType;
import com.bank.bms.analytics.enum_.AnalyticsPeriod;
import com.bank.bms.analytics.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/analytics")
@RequiredArgsConstructor
public class AdminAnalyticsController {

    private final AnalyticsOrchestrationService orchestrationService;
    private final TimeSeriesAnalyticsService timeSeriesAnalyticsService;
    private final TrendAnalyticsService trendAnalyticsService;
    private final RevenueAnalyticsService revenueAnalyticsService;
    private final FraudAnalyticsService fraudAnalyticsService;

    @PostMapping("/dashboard")
    public List<DashboardMetricResponse> loadDashboard(
            @RequestBody DashboardRequest request
    ) {
        return orchestrationService.loadDashboard(request);
    }

    @PostMapping("/timeseries")
    public List<TimeSeriesResponse> timeSeries(
            @RequestBody AnalyticsFilterRequest filter,
            @RequestParam AnalyticsPeriod period,
            @RequestParam AnalyticsMetricType metricType
    ) {
        return timeSeriesAnalyticsService.generateTimeSeries(
                filter,
                TimeSeriesRequest.builder()
                        .period(period)
                        .metricType(metricType)
                        .build()
        );
    }

    @PostMapping("/trend")
    public TrendComparisonResponse compareTrend(
            @RequestBody TrendComparisonRequest request
    ) {
        return trendAnalyticsService.compareTrend(request);
    }

    @PostMapping("/revenue")
    public RevenueAnalyticsResponse revenueAnalytics(
            @RequestBody AnalyticsFilterRequest filter
    ) {
        return revenueAnalyticsService.getRevenueAnalytics(filter);
    }

    @PostMapping("/fraud")
    public FraudAnalyticsResponse fraudAnalytics(
            @RequestBody AnalyticsFilterRequest filter
    ) {
        return fraudAnalyticsService.getFraudAnalytics(filter);
    }
}
