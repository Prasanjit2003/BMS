package com.bank.bms.fraud.service;

import com.bank.bms.fraud.dto.request.FraudEvaluationRequest;
import com.bank.bms.fraud.enum_.FraudSeverity;

public interface FraudRuleEngineService {

    FraudSeverity evaluateRules(FraudEvaluationRequest request);
}
