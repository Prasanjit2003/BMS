package com.bank.bms.transaction.controller;

import com.bank.bms.transaction.dto.request.ApproveTransactionRequest;
import com.bank.bms.transaction.service.TransactionApprovalService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employee/transactions")
public class EmployeeTransactionController {

    private final TransactionApprovalService approvalService;

    public EmployeeTransactionController(TransactionApprovalService approvalService) {
        this.approvalService = approvalService;
    }

    @PostMapping("/{transactionId}/approve")
    public void approveTransaction(
            @PathVariable Long transactionId,
            @Valid @RequestBody ApproveTransactionRequest request
    ) {
        approvalService.approve(transactionId, request.getApprovedBy());
    }

    @PostMapping("/{transactionId}/reject")
    public void rejectTransaction(
            @PathVariable Long transactionId,
            @RequestHeader("X-Actor") String actor
    ) {
        approvalService.reject(transactionId, actor);
    }
}
