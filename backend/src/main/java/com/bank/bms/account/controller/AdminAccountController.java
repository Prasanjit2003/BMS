package com.bank.bms.account.controller;

import com.bank.bms.account.dto.request.SearchAccountRequest;
import com.bank.bms.account.dto.request.UpdateAccountStatusRequest;
import com.bank.bms.account.dto.response.PagedAccountResponse;
import com.bank.bms.account.service.AccountQueryService;
import com.bank.bms.account.service.AccountApprovalService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/accounts")
public class AdminAccountController {

    private final AccountQueryService accountQueryService;
    private final AccountApprovalService accountApprovalService;

    public AdminAccountController(
            AccountQueryService accountQueryService,
            AccountApprovalService accountApprovalService
    ) {
        this.accountQueryService = accountQueryService;
        this.accountApprovalService = accountApprovalService;
    }

    @PostMapping("/search")
    public PagedAccountResponse search(
            @RequestBody SearchAccountRequest request,
            Pageable pageable
    ) {
        return accountQueryService.search(request, pageable);
    }

    @PostMapping("/{accountId}/reject")
    public void rejectAccount(
            @PathVariable Long accountId,
            @RequestHeader("X-Actor") String actor
    ) {
        accountApprovalService.reject(accountId, actor);
    }
}
