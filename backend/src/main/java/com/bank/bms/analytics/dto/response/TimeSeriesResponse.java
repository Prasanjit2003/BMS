package com.bank.bms.analytics.dto.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TimeSeriesResponse {

    private LocalDate period;
    private Number value;
}
