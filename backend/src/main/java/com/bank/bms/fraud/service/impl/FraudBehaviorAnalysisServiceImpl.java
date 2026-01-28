package com.bank.bms.fraud.service.impl;

import com.bank.bms.fraud.dto.request.FraudEvaluationRequest;
import com.bank.bms.fraud.service.FraudBehaviorAnalysisService;
import org.springframework.stereotype.Service;

@Service
public class FraudBehaviorAnalysisServiceImpl implements FraudBehaviorAnalysisService {

    @Override
    public boolean isBehaviorAnomalous(FraudEvaluationRequest request) {

        return request.getAttributes() != null
                && request.getAttributes().containsKey("unusualPattern");
    }
}
