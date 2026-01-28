package com.bank.bms.loan.controller;

import com.bank.bms.loan.service.LoanApprovalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employee/loans")
public class EmployeeLoanController {

    private final LoanApprovalService loanApprovalService;

    public EmployeeLoanController(LoanApprovalService loanApprovalService) {
        this.loanApprovalService = loanApprovalService;
    }

    @PostMapping("/{loanId}/recommend")
    public void recommendLoan(
            @PathVariable Long loanId,
            @RequestHeader("X-Actor") String actor
    ) {
        loanApprovalService.approve(loanId, actor);
    }
}
