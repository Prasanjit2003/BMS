package com.bank.bms.loan.controller;

import com.bank.bms.loan.dto.request.SearchLoanRequest;
import com.bank.bms.loan.dto.response.PagedLoanResponse;
import com.bank.bms.loan.service.LoanApprovalService;
import com.bank.bms.loan.service.LoanQueryService;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/loans")
public class AdminLoanController {

    private final LoanApprovalService loanApprovalService;
    private final LoanQueryService loanQueryService;

    public AdminLoanController(
            LoanApprovalService loanApprovalService,
            LoanQueryService loanQueryService
    ) {
        this.loanApprovalService = loanApprovalService;
        this.loanQueryService = loanQueryService;
    }

    @PostMapping("/{loanId}/approve")
    public void approveLoan(
            @PathVariable Long loanId,
            @RequestHeader("X-Actor") String actor
    ) {
        loanApprovalService.approve(loanId, actor);
    }

    @PostMapping("/{loanId}/reject")
    public void rejectLoan(
            @PathVariable Long loanId,
            @RequestHeader("X-Actor") String actor
    ) {
        loanApprovalService.reject(loanId, actor);
    }

    @PostMapping("/search")
    public PagedLoanResponse searchLoans(
            @RequestBody SearchLoanRequest request,
            Pageable pageable
    ) {
        return loanQueryService.search(request, pageable);
    }
}
