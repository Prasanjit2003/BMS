package com.bank.bms.analytics.dto.request;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsFilterRequest {

    private LocalDate fromDate;
    private LocalDate toDate;
    private String status;
    private String product;
    private String branch;
}
