package com.bank.bms.loan.dto.request;

import com.bank.bms.loan.enum_.LoanTenureUnit;
import com.bank.bms.loan.enum_.LoanType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ApplyLoanRequest {

    @NotNull
    private Long userId;

    @NotNull
    private LoanType loanType;

    @NotNull
    @Positive
    private BigDecimal principalAmount;

    @NotNull
    @Positive
    private BigDecimal interestRate;

    @Positive
    private int tenure;

    @NotNull
    private LoanTenureUnit tenureUnit;
}
