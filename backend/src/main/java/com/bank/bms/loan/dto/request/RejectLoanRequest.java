package com.bank.bms.loan.dto.request;

import com.bank.bms.loan.enum_.LoanRejectionReason;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RejectLoanRequest {

    @NotNull
    private LoanRejectionReason reason;

    @NotNull
    private String rejectedBy;
}
