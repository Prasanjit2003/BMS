package com.bank.bms.transaction.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ApproveTransactionRequest {

    @NotBlank
    private String approvedBy;
}
