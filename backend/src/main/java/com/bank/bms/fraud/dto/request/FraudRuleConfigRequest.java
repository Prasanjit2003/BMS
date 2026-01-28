package com.bank.bms.fraud.dto.request;

import com.bank.bms.fraud.enum_.FraudRuleType;
import com.bank.bms.fraud.enum_.FraudSeverity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudRuleConfigRequest {

    @NotBlank
    private String ruleName;

    @NotNull
    private FraudRuleType ruleType;

    @NotBlank
    private String ruleExpression;

    @NotNull
    private FraudSeverity severity;

    private boolean active;
}
