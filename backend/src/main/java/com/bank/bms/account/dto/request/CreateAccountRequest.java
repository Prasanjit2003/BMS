package com.bank.bms.account.dto.request;

import com.bank.bms.account.enum_.AccountSource;
import com.bank.bms.account.enum_.AccountType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAccountRequest {

    @NotNull
    private Long userId;

    @NotNull
    private AccountType accountType;

    @NotNull
    private AccountSource source;
}
