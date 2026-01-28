package com.bank.bms.analytics.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionAnalyticsResponse {

    private Long transactionCount;
    private Double transactionAmount;
}
