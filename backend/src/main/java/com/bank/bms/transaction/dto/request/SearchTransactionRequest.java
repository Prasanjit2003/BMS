package com.bank.bms.transaction.dto.request;

import com.bank.bms.transaction.enum_.TransactionStatus;
import com.bank.bms.transaction.enum_.TransactionType;
import lombok.Data;

@Data
public class SearchTransactionRequest {

    private TransactionStatus status;
    private TransactionType transactionType;
    private Long accountId;
}
