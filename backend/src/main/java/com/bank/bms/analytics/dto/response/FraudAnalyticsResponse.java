package com.bank.bms.analytics.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudAnalyticsResponse {

    private Long totalFraudCases;
    private Long confirmedFrauds;
    private Double fraudRate;
}
