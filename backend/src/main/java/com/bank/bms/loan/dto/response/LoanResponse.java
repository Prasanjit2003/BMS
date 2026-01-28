package com.bank.bms.loan.dto.response;

import com.bank.bms.loan.enum_.LoanStatus;
import com.bank.bms.loan.enum_.LoanType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class LoanResponse {

    private Long loanId;
    private String loanNumber;
    private LoanType loanType;
    private LoanStatus status;
    private BigDecimal principalAmount;
    private BigDecimal outstandingAmount;
    private BigDecimal interestRate;
}
