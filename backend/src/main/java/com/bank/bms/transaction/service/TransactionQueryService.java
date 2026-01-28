package com.bank.bms.transaction.service;

import com.bank.bms.transaction.dto.request.SearchTransactionRequest;
import com.bank.bms.transaction.dto.response.PagedTransactionResponse;
import org.springframework.data.domain.Pageable;

public interface TransactionQueryService {

    PagedTransactionResponse search(SearchTransactionRequest request, Pageable pageable);
}
