package com.bank.bms.transaction.controller;

import com.bank.bms.transaction.dto.request.SearchTransactionRequest;
import com.bank.bms.transaction.dto.response.PagedTransactionResponse;
import com.bank.bms.transaction.service.TransactionQueryService;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/transactions")
public class AdminTransactionController {

    private final TransactionQueryService queryService;

    public AdminTransactionController(TransactionQueryService queryService) {
        this.queryService = queryService;
    }

    @PostMapping("/search")
    public PagedTransactionResponse searchTransactions(
            @RequestBody SearchTransactionRequest request,
            Pageable pageable
    ) {
        return queryService.search(request, pageable);
    }
}
