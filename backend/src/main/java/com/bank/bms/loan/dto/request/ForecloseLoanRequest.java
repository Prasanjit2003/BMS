package com.bank.bms.loan.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ForecloseLoanRequest {

    @NotNull
    private Long loanId;

    @NotNull
    private String requestedBy;
}
