package com.bank.bms.fraud.dto.request;

import com.bank.bms.fraud.enum_.FraudSeverity;
import com.bank.bms.fraud.enum_.FraudStatus;
import com.bank.bms.fraud.enum_.FraudType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudSearchRequest {

    private Long userId;

    private FraudType fraudType;

    private FraudSeverity severity;

    private FraudStatus status;

    private LocalDateTime fromDate;

    private LocalDateTime toDate;
}
