package com.bank.bms.analytics.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardMetricResponse {

    private String metric;
    private Number value;
}
