package com.bank.bms.compliance.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceDashboardResponse {

    private Long totalRecords;
    private Long compliantCount;
    private Long nonCompliantCount;
    private Long exceptionCount;
}
