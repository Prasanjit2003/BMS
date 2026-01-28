package com.bank.bms.account.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ApproveAccountRequest {

    @NotBlank
    private String approvedBy;
}
