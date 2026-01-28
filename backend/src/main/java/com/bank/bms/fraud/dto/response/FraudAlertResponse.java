package com.bank.bms.fraud.dto.response;

import com.bank.bms.fraud.enum_.FraudSeverity;
import com.bank.bms.fraud.enum_.FraudType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudAlertResponse {

    private Long alertId;

    private FraudType fraudType;

    private FraudSeverity severity;

    private String description;

    private LocalDateTime triggeredAt;
}
