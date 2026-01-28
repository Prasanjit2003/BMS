package com.bank.bms.transaction.controller;

import com.bank.bms.transaction.dto.request.CreateTransactionRequest;
import com.bank.bms.transaction.dto.response.TransactionResponse;
import com.bank.bms.transaction.dto.response.TransactionStatusResponse;
import com.bank.bms.transaction.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer/transactions")
public class CustomerTransactionController {

    private final TransactionService transactionService;

    public CustomerTransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public TransactionResponse createTransaction(
            @Valid @RequestBody CreateTransactionRequest request
    ) {
        return transactionService.initiate(request);
    }

    @GetMapping("/{referenceNumber}/status")
    public TransactionStatusResponse getStatus(
            @PathVariable String referenceNumber
    ) {
        return transactionService.getStatus(referenceNumber);
    }
}
