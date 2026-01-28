package com.bank.bms.compliance.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExceptionComplianceResponse {

    private Long totalExceptions;
    private String mostCommonException;
}
