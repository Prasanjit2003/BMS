package com.bank.bms.fraud.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudRiskScoreResponse {

    private Long userId;

    private Integer riskScore;

    private String riskLevel;
}
