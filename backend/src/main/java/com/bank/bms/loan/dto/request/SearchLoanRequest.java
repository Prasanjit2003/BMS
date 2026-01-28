package com.bank.bms.loan.dto.request;

import com.bank.bms.loan.enum_.LoanStatus;
import com.bank.bms.loan.enum_.LoanType;
import lombok.Data;

@Data
public class SearchLoanRequest {

    private LoanStatus status;
    private LoanType loanType;
    private Long userId;
}
