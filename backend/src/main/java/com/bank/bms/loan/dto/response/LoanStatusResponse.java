package com.bank.bms.loan.dto.response;

import com.bank.bms.loan.enum_.LoanStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoanStatusResponse {

    private String loanNumber;
    private LoanStatus status;
}
