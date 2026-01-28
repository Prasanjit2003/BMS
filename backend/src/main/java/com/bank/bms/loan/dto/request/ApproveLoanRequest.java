package com.bank.bms.loan.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ApproveLoanRequest {

    @NotBlank
    private String approvedBy;
}
