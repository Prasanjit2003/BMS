package com.bank.bms.account.controller;

import com.bank.bms.account.service.AccountApprovalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employee/accounts")
public class EmployeeAccountController {

    private final AccountApprovalService accountApprovalService;

    public EmployeeAccountController(AccountApprovalService accountApprovalService) {
        this.accountApprovalService = accountApprovalService;
    }

    @PostMapping("/{accountId}/approve")
    public void approveAccount(
            @PathVariable Long accountId,
            @RequestHeader("X-Actor") String actor
    ) {
        accountApprovalService.approve(accountId, actor);
    }
}
