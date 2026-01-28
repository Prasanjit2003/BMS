package com.bank.bms.analytics.dto.request;

import com.bank.bms.analytics.enum_.AnalyticsMetricType;
import com.bank.bms.analytics.enum_.AnalyticsPeriod;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TimeSeriesRequest {

    private AnalyticsPeriod period;
    private AnalyticsMetricType metricType;
}
