package com.bank.bms.account.service;

import com.bank.bms.account.dto.request.CreateAccountRequest;
import com.bank.bms.account.dto.response.AccountResponse;

import java.util.List;

public interface AccountService {

    AccountResponse createAccount(CreateAccountRequest request);

    List<AccountResponse> getAccountsByUser(Long userId);
}
