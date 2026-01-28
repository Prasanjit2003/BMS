package com.bank.bms.loan.controller;

import com.bank.bms.loan.dto.request.ApplyLoanRequest;
import com.bank.bms.loan.dto.response.LoanResponse;
import com.bank.bms.loan.dto.response.LoanStatusResponse;
import com.bank.bms.loan.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer/loans")
public class CustomerLoanController {

    private final LoanService loanService;

    public CustomerLoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public LoanResponse applyLoan(@Valid @RequestBody ApplyLoanRequest request) {
        return loanService.apply(request);
    }

    @GetMapping("/{loanNumber}/status")
    public LoanStatusResponse getLoanStatus(@PathVariable String loanNumber) {
        return loanService.getStatus(loanNumber);
    }
}
