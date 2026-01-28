package com.bank.bms.analytics.dto.request;

import com.bank.bms.analytics.enum_.TrendType;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrendComparisonRequest {

    private LocalDate currentFromDate;
    private LocalDate currentToDate;
    private LocalDate previousFromDate;
    private LocalDate previousToDate;
    private TrendType trendType;
}
