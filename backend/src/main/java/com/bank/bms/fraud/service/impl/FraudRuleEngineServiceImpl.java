package com.bank.bms.fraud.service.impl;

import com.bank.bms.fraud.dto.request.FraudEvaluationRequest;
import com.bank.bms.fraud.enum_.FraudRuleType;
import com.bank.bms.fraud.enum_.FraudSeverity;
import com.bank.bms.fraud.repository.FraudRuleRepository;
import com.bank.bms.fraud.service.FraudRuleEngineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FraudRuleEngineServiceImpl implements FraudRuleEngineService {

    private final FraudRuleRepository fraudRuleRepository;

    @Override
    public FraudSeverity evaluateRules(FraudEvaluationRequest request) {

        return fraudRuleRepository.findByActiveTrue()
                .stream()
                .map(rule -> rule.getSeverity())
                .max(Enum::compareTo)
                .orElse(FraudSeverity.LOW);
    }
}
