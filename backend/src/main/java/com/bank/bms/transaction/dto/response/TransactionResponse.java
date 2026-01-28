package com.bank.bms.transaction.dto.response;

import com.bank.bms.transaction.enum_.TransactionStatus;
import com.bank.bms.transaction.enum_.TransactionType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class TransactionResponse {

    private Long transactionId;
    private String referenceNumber;
    private Long fromAccountId;
    private Long toAccountId;
    private BigDecimal amount;
    private TransactionType transactionType;
    private TransactionStatus status;
}
