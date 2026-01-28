package com.bank.bms.fraud.service.impl;

import com.bank.bms.fraud.dto.request.FraudEvaluationRequest;
import com.bank.bms.fraud.dto.response.FraudEvaluationResponse;
import com.bank.bms.fraud.enum_.FraudDecision;
import com.bank.bms.fraud.enum_.FraudSeverity;
import com.bank.bms.fraud.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FraudDetectionServiceImpl implements FraudDetectionService {

    private final FraudRuleEngineService ruleEngineService;
    private final FraudRiskScoringService riskScoringService;
    private final FraudBehaviorAnalysisService behaviorAnalysisService;

    @Override
    public FraudEvaluationResponse evaluateFraud(FraudEvaluationRequest request) {

        FraudSeverity ruleSeverity = ruleEngineService.evaluateRules(request);
        int riskScore = riskScoringService.calculateRiskScore(request);
        boolean anomalous = behaviorAnalysisService.isBehaviorAnomalous(request);

        FraudDecision decision;

        if (ruleSeverity == FraudSeverity.CRITICAL || riskScore >= 90) {
            decision = FraudDecision.BLOCK;
        } else if (anomalous || riskScore >= 60) {
            decision = FraudDecision.STEP_UP_AUTH;
        } else {
            decision = FraudDecision.ALLOW;
        }

        return FraudEvaluationResponse.builder()
                .decision(decision)
                .severity(ruleSeverity)
                .riskScore(riskScore)
                .message("Fraud evaluation completed")
                .build();
    }
}
