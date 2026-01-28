package com.bank.bms.fraud.dto.response;

import com.bank.bms.fraud.enum_.FraudCaseOutcome;
import com.bank.bms.fraud.enum_.FraudStatus;
import com.bank.bms.fraud.enum_.FraudType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudCaseResponse {

    private Long fraudCaseId;

    private String caseReference;

    private Long userId;

    private FraudType fraudType;

    private FraudStatus status;

    private FraudCaseOutcome outcome;

    private String remarks;

    private LocalDateTime openedAt;

    private LocalDateTime closedAt;
}
