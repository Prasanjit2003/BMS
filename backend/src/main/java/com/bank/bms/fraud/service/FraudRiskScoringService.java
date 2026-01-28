package com.bank.bms.fraud.service;

import com.bank.bms.fraud.dto.request.FraudEvaluationRequest;

public interface FraudRiskScoringService {

    int calculateRiskScore(FraudEvaluationRequest request);

    String resolveRiskLevel(int riskScore);
}
