package com.bank.bms.analytics.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrendComparisonResponse {

    private Number currentValue;
    private Number previousValue;
    private Number changeValue;
    private Double changePercentage;
}
