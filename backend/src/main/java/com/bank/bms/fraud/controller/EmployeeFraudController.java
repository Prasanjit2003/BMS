package com.bank.bms.fraud.controller;

import com.bank.bms.fraud.dto.request.UpdateFraudCaseRequest;
import com.bank.bms.fraud.dto.response.FraudCaseResponse;
import com.bank.bms.fraud.dto.request.FraudSearchRequest;
import com.bank.bms.fraud.dto.response.PagedFraudCaseResponse;
import com.bank.bms.fraud.service.FraudCaseManagementService;
import com.bank.bms.fraud.service.FraudQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee/fraud")
@RequiredArgsConstructor
public class EmployeeFraudController {

    private final FraudCaseManagementService fraudCaseManagementService;
    private final FraudQueryService fraudQueryService;

    @PostMapping("/cases/search")
    public PagedFraudCaseResponse searchFraudCases(
            @RequestBody FraudSearchRequest request,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return fraudQueryService.searchFraudCases(request, page, size);
    }

    @PutMapping("/cases")
    public FraudCaseResponse updateFraudCase(
            @RequestBody UpdateFraudCaseRequest request
    ) {
        return fraudCaseManagementService.updateCase(request);
    }

    @GetMapping("/cases/{caseId}")
    public FraudCaseResponse getFraudCase(
            @PathVariable Long caseId
    ) {
        return fraudCaseManagementService.getCaseById(caseId);
    }
}
