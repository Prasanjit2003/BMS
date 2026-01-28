package com.bank.bms.fraud.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudDashboardResponse {

    private Long totalAlerts;

    private Long openCases;

    private Long confirmedFrauds;

    private Long falsePositives;

    private Double highRiskPercentage;
}
