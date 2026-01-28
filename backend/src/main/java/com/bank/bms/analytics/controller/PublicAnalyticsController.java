package com.bank.bms.analytics.controller;

import com.bank.bms.analytics.dto.response.PublicAnalyticsSummaryResponse;
import com.bank.bms.analytics.service.PublicAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analytics/public")
@RequiredArgsConstructor
public class PublicAnalyticsController {

    private final PublicAnalyticsService publicAnalyticsService;

    @GetMapping("/summary")
    public PublicAnalyticsSummaryResponse getSummary() {
        return publicAnalyticsService.getPublicSummary();
    }
}
