package com.bank.bms.analytics.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountAnalyticsResponse {

    private Long totalAccounts;
    private Double totalBalance;
    private String dominantAccountType;
}
