package com.bank.bms.fraud.service;

import com.bank.bms.fraud.dto.request.FraudSearchRequest;
import com.bank.bms.fraud.dto.response.FraudDashboardResponse;
import com.bank.bms.fraud.dto.response.PagedFraudCaseResponse;

public interface FraudQueryService {

    PagedFraudCaseResponse searchFraudCases(FraudSearchRequest request, int page, int size);

    FraudDashboardResponse getFraudDashboardMetrics();
}
