package com.bank.bms.analytics.dto.request;

import com.bank.bms.analytics.enum_.ReportFormat;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportExportRequest {

    private ReportFormat format;
    private AnalyticsFilterRequest filters;
    private List<String> columns;
}
