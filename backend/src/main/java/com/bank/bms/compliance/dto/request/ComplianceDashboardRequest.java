package com.bank.bms.compliance.dto.request;

import com.bank.bms.compliance.enum_.ComplianceReportType;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceDashboardRequest {

    private ComplianceReportType dashboardType;
}
