package com.bank.bms.account.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PagedAccountResponse {

    private List<AccountResponse> accounts;
    private int page;
    private int size;
    private long totalElements;
}
