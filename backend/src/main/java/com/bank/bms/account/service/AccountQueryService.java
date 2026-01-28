package com.bank.bms.account.service;

import com.bank.bms.account.dto.request.SearchAccountRequest;
import com.bank.bms.account.dto.response.PagedAccountResponse;
import org.springframework.data.domain.Pageable;

public interface AccountQueryService {

    PagedAccountResponse search(SearchAccountRequest request, Pageable pageable);
}
