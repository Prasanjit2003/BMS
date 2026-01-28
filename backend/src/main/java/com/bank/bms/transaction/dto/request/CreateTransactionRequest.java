package com.bank.bms.transaction.dto.request;

import com.bank.bms.transaction.enum_.TransactionType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateTransactionRequest {

    @NotNull
    private Long fromAccountId;

    @NotNull
    private Long toAccountId;

    @NotNull
    @Positive
    private BigDecimal amount;

    @NotNull
    private TransactionType transactionType;

    private String idempotencyKey;
}
