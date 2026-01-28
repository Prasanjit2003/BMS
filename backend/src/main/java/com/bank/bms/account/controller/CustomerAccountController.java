package com.bank.bms.account.controller;

import com.bank.bms.account.dto.request.CreateAccountRequest;
import com.bank.bms.account.dto.response.AccountResponse;
import com.bank.bms.account.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customer/accounts")
public class CustomerAccountController {

    private final AccountService accountService;

    public CustomerAccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public AccountResponse applyForAccount(
            @Valid @RequestBody CreateAccountRequest request
    ) {
        return accountService.createAccount(request);
    }

    @GetMapping("/{userId}")
    public List<AccountResponse> getMyAccounts(@PathVariable Long userId) {
        return accountService.getAccountsByUser(userId);
    }
}
