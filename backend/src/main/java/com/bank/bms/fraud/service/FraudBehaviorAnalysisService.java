package com.bank.bms.fraud.service;

import com.bank.bms.fraud.dto.request.FraudEvaluationRequest;

public interface FraudBehaviorAnalysisService {

    boolean isBehaviorAnomalous(FraudEvaluationRequest request);
}
