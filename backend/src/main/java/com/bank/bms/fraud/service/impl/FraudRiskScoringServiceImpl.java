package com.bank.bms.fraud.service.impl;

import com.bank.bms.fraud.dto.request.FraudEvaluationRequest;
import com.bank.bms.fraud.service.FraudRiskScoringService;
import org.springframework.stereotype.Service;

@Service
public class FraudRiskScoringServiceImpl implements FraudRiskScoringService {

    @Override
    public int calculateRiskScore(FraudEvaluationRequest request) {

        int score = 0;

        if (request.getAmount() != null && request.getAmount().intValue() > 50000) {
            score += 30;
        }

        if (request.getIpAddress() != null) {
            score += 10;
        }

        if (request.getDeviceId() != null) {
            score += 10;
        }

        return Math.min(score, 100);
    }

    @Override
    public String resolveRiskLevel(int riskScore) {

        if (riskScore >= 80) return "HIGH";
        if (riskScore >= 50) return "MEDIUM";
        return "LOW";
    }
}
