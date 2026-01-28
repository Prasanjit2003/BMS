package com.bank.bms.compliance.dto.request;

import com.bank.bms.compliance.enum_.ComplianceModuleType;
import com.bank.bms.compliance.enum_.ComplianceStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceFilterRequest {

    private LocalDate fromDate;
    private LocalDate toDate;
    private ComplianceModuleType moduleType;
    private ComplianceStatus status;
}
