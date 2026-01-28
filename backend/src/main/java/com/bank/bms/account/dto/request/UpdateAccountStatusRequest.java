package com.bank.bms.account.dto.request;

import com.bank.bms.account.enum_.AccountBlockReason;
import com.bank.bms.account.enum_.AccountStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateAccountStatusRequest {

    @NotNull
    private AccountStatus newStatus;

    private AccountBlockReason blockReason;

    @NotNull
    private String changedBy;
}
