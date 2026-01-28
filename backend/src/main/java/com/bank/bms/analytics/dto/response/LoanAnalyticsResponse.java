package com.bank.bms.analytics.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanAnalyticsResponse {

    private Long totalLoans;
    private Double totalDisbursedAmount;
    private Double npaRate;
}
