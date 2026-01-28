package com.bank.bms.account.dto.response;

import com.bank.bms.account.enum_.AccountSource;
import com.bank.bms.account.enum_.AccountStatus;
import com.bank.bms.account.enum_.AccountType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class AccountResponse {

    private Long accountId;
    private String accountNumber;
    private AccountType accountType;
    private AccountStatus status;
    private AccountSource source;
    private BigDecimal availableBalance;
    private boolean debitBlocked;
    private boolean creditBlocked;
}
