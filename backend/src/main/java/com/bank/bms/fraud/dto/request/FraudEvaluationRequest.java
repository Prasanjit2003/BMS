package com.bank.bms.fraud.dto.request;

import com.bank.bms.fraud.enum_.FraudType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudEvaluationRequest {

    @NotNull
    private FraudType fraudType;

    @NotNull
    private Long userId;

    private String referenceId; 

    private BigDecimal amount;

    private String ipAddress;

    private String deviceId;

    private String geoLocation;

    private LocalDateTime eventTime;

    private Map<String, Object> attributes;
}
