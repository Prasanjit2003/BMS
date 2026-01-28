package com.bank.bms.fraud.controller;

import com.bank.bms.fraud.dto.request.TakeFraudActionRequest;
import com.bank.bms.fraud.dto.response.FraudDashboardResponse;
import com.bank.bms.fraud.service.FraudActionService;
import com.bank.bms.fraud.service.FraudQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/fraud")
@RequiredArgsConstructor
public class AdminFraudController {

    private final FraudActionService fraudActionService;
    private final FraudQueryService fraudQueryService;

    @PostMapping("/actions")
    public void takeFraudAction(
            @RequestBody TakeFraudActionRequest request
    ) {
        fraudActionService.takeAction(request);
    }

    @GetMapping("/dashboard")
    public FraudDashboardResponse getFraudDashboard() {
        return fraudQueryService.getFraudDashboardMetrics();
    }
}
