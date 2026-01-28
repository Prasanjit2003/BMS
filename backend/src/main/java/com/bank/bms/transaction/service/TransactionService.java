package com.bank.bms.transaction.service;

import com.bank.bms.transaction.dto.request.CreateTransactionRequest;
import com.bank.bms.transaction.dto.response.TransactionResponse;
import com.bank.bms.transaction.dto.response.TransactionStatusResponse;

public interface TransactionService {

    TransactionResponse initiate(CreateTransactionRequest request);

    TransactionStatusResponse getStatus(String referenceNumber);
}
