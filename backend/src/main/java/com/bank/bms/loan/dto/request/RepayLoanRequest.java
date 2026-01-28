package com.bank.bms.loan.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RepayLoanRequest {

    @NotNull
    private Long loanId;

    @NotNull
    private Long emiScheduleId;

    @Positive
    private BigDecimal amount;
}
