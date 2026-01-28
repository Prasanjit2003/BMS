package com.bank.bms.compliance.dto.request;

import com.bank.bms.analytics.enum_.ReportFormat;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceExportRequest {

    private ReportFormat format;
    private ComplianceFilterRequest filter;
}
