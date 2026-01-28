package com.bank.bms.analytics.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RevenueAnalyticsResponse {

    private Double totalRevenue;
    private Double interestIncome;
    private Double feeIncome;
}
