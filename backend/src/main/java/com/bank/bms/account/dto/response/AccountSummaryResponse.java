package com.bank.bms.account.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccountSummaryResponse {

    private long totalAccounts;
    private long activeAccounts;
    private long blockedAccounts;
}
