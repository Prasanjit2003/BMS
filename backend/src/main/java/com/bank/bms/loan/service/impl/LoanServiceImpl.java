package com.bank.bms.loan.service.impl;

import com.bank.bms.loan.audit.LoanAuditService;
import com.bank.bms.loan.dto.request.ApplyLoanRequest;
import com.bank.bms.loan.dto.response.LoanResponse;
import com.bank.bms.loan.dto.response.LoanStatusResponse;
import com.bank.bms.loan.entity.Loan;
import com.bank.bms.loan.enum_.LoanStatus;
import com.bank.bms.loan.event.LoanEventProducer;
import com.bank.bms.loan.event.LoanEventType;
import com.bank.bms.loan.repository.LoanRepository;
import com.bank.bms.loan.service.LoanEligibilityService;
import com.bank.bms.loan.service.LoanScheduleService;
import com.bank.bms.loan.service.LoanService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final LoanEligibilityService eligibilityService;
    private final LoanScheduleService scheduleService;
    private final LoanAuditService auditService;
    private final LoanEventProducer eventProducer;

    public LoanServiceImpl(
            LoanRepository loanRepository,
            LoanEligibilityService eligibilityService,
            LoanScheduleService scheduleService,
            LoanAuditService auditService,
            LoanEventProducer eventProducer
    ) {
        this.loanRepository = loanRepository;
        this.eligibilityService = eligibilityService;
        this.scheduleService = scheduleService;
        this.auditService = auditService;
        this.eventProducer = eventProducer;
    }

    @Override
    public LoanResponse apply(ApplyLoanRequest request) {

        Loan loan = loanRepository.save(
                Loan.builder()
                        .loanNumber(UUID.randomUUID().toString())
                        .userId(request.getUserId())
                        .loanType(request.getLoanType())
                        .principalAmount(request.getPrincipalAmount())
                        .interestRate(request.getInterestRate())
                        .tenure(request.getTenure())
                        .tenureUnit(request.getTenureUnit())
                        .status(LoanStatus.APPLIED)
                        .build()
        );

        eligibilityService.checkEligibility(loan);
        scheduleService.generateSchedule(loan);

        auditService.log(loan.getId(), "LOAN_APPLIED", "SYSTEM");
        eventProducer.publish(LoanEventType.LOAN_APPLIED, loan.getId(), loan.getUserId(), loan.getLoanNumber());

        return LoanResponse.builder()
                .loanId(loan.getId())
                .loanNumber(loan.getLoanNumber())
                .loanType(loan.getLoanType())
                .status(loan.getStatus())
                .principalAmount(loan.getPrincipalAmount())
                .outstandingAmount(loan.getOutstandingAmount())
                .interestRate(loan.getInterestRate())
                .build();
    }

    @Override
    public LoanStatusResponse getStatus(String loanNumber) {

        Loan loan = loanRepository.findByLoanNumber(loanNumber).orElseThrow();

        return LoanStatusResponse.builder()
                .loanNumber(loanNumber)
                .status(loan.getStatus())
                .build();
    }
}
