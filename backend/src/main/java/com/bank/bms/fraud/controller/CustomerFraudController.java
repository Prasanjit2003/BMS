package com.bank.bms.fraud.controller;

import com.bank.bms.fraud.dto.request.CreateFraudCaseRequest;
import com.bank.bms.fraud.dto.response.FraudAlertResponse;
import com.bank.bms.fraud.dto.response.FraudCaseResponse;
import com.bank.bms.fraud.service.FraudCaseManagementService;
import com.bank.bms.fraud.service.FraudQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer/fraud")
@RequiredArgsConstructor
public class CustomerFraudController {

    private final FraudCaseManagementService fraudCaseManagementService;
    private final FraudQueryService fraudQueryService;

    @PostMapping("/cases")
    public FraudCaseResponse raiseFraudCase(
            @RequestBody CreateFraudCaseRequest request
    ) {
        return fraudCaseManagementService.createCase(request);
    }

    @GetMapping("/cases/{caseId}")
    public FraudCaseResponse getFraudCase(
            @PathVariable Long caseId
    ) {
        return fraudCaseManagementService.getCaseById(caseId);
    }

    @GetMapping("/alerts")
    public List<FraudAlertResponse> getMyFraudAlerts() {
        return List.of();
    }
}
