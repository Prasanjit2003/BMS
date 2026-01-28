package com.bank.bms.transaction.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PagedTransactionResponse {

    private List<TransactionResponse> transactions;
    private int page;
    private int size;
    private long totalElements;
}
