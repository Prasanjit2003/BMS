package com.bank.bms.compliance.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SlaComplianceResponse {

    private Long totalTracked;
    private Long breachedCount;
}
