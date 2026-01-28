package com.bank.bms.fraud.service;

import com.bank.bms.fraud.dto.request.FraudEvaluationRequest;
import com.bank.bms.fraud.dto.response.FraudEvaluationResponse;

public interface FraudDetectionService {

    FraudEvaluationResponse evaluateFraud(FraudEvaluationRequest request);
}
