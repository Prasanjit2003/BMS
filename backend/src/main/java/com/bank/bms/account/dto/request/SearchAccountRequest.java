package com.bank.bms.account.dto.request;

import com.bank.bms.account.enum_.AccountStatus;
import com.bank.bms.account.enum_.AccountType;
import lombok.Data;

@Data
public class SearchAccountRequest {

    private AccountStatus status;
    private AccountType accountType;
}
