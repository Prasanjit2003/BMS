package com.bank.bms.loan.service.impl;

import com.bank.bms.loan.audit.LoanAuditService;
import com.bank.bms.loan.entity.Loan;
import com.bank.bms.loan.entity.LoanApproval;
import com.bank.bms.loan.enum_.LoanStatus;
import com.bank.bms.loan.event.LoanEventProducer;
import com.bank.bms.loan.event.LoanEventType;
import com.bank.bms.loan.repository.LoanApprovalRepository;
import com.bank.bms.loan.repository.LoanRepository;
import com.bank.bms.loan.service.LoanApprovalService;
import org.springframework.stereotype.Service;

@Service
public class LoanApprovalServiceImpl implements LoanApprovalService {

    private final LoanRepository loanRepository;
    private final LoanApprovalRepository approvalRepository;
    private final LoanAuditService auditService;
    private final LoanEventProducer eventProducer;

    public LoanApprovalServiceImpl(
            LoanRepository loanRepository,
            LoanApprovalRepository approvalRepository,
            LoanAuditService auditService,
            LoanEventProducer eventProducer
    ) {
        this.loanRepository = loanRepository;
        this.approvalRepository = approvalRepository;
        this.auditService = auditService;
        this.eventProducer = eventProducer;
    }

    @Override
    public void approve(Long loanId, String approvedBy) {

        Loan loan = loanRepository.findById(loanId).orElseThrow();
        loan.setStatus(LoanStatus.APPROVED);
        loanRepository.save(loan);

        approvalRepository.save(
                LoanApproval.builder()
                        .loanId(loanId)
                        .status(LoanStatus.APPROVED)
                        .actionBy(approvedBy)
                        .build()
        );

        auditService.log(loanId, "LOAN_APPROVED", approvedBy);
        eventProducer.publish(LoanEventType.LOAN_APPROVED, loanId, loan.getUserId(), loan.getLoanNumber());
    }

    @Override
    public void reject(Long loanId, String rejectedBy) {

        Loan loan = loanRepository.findById(loanId).orElseThrow();
        loan.setStatus(LoanStatus.DEFAULTED);
        loanRepository.save(loan);

        approvalRepository.save(
                LoanApproval.builder()
                        .loanId(loanId)
                        .status(LoanStatus.DEFAULTED)
                        .actionBy(rejectedBy)
                        .build()
        );

        auditService.log(loanId, "LOAN_REJECTED", rejectedBy);
        eventProducer.publish(LoanEventType.LOAN_REJECTED, loanId, loan.getUserId(), loan.getLoanNumber());
    }
}
