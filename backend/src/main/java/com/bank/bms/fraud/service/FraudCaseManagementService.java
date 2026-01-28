package com.bank.bms.fraud.service;

import com.bank.bms.fraud.dto.request.CreateFraudCaseRequest;
import com.bank.bms.fraud.dto.request.UpdateFraudCaseRequest;
import com.bank.bms.fraud.dto.response.FraudCaseResponse;

public interface FraudCaseManagementService {

    FraudCaseResponse createCase(CreateFraudCaseRequest request);

    FraudCaseResponse updateCase(UpdateFraudCaseRequest request);

    FraudCaseResponse getCaseById(Long fraudCaseId);
}
