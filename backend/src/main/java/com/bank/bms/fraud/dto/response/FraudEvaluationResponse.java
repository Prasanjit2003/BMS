package com.bank.bms.fraud.dto.response;

import com.bank.bms.fraud.enum_.FraudDecision;
import com.bank.bms.fraud.enum_.FraudSeverity;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudEvaluationResponse {

    private FraudDecision decision;

    private FraudSeverity severity;

    private Integer riskScore;

    private String message;
}
