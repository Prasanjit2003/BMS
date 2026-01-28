package com.bank.bms.loan.service.impl;

import com.bank.bms.loan.dto.request.SearchLoanRequest;
import com.bank.bms.loan.dto.response.LoanResponse;
import com.bank.bms.loan.dto.response.PagedLoanResponse;
import com.bank.bms.loan.entity.Loan;
import com.bank.bms.loan.repository.LoanRepository;
import com.bank.bms.loan.service.LoanQueryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class LoanQueryServiceImpl implements LoanQueryService {

    private final LoanRepository loanRepository;

    public LoanQueryServiceImpl(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    public PagedLoanResponse search(SearchLoanRequest request, Pageable pageable) {

        Page<Loan> page = loanRepository.findAll(pageable);

        return PagedLoanResponse.builder()
                .loans(page.getContent().stream()
                        .map(loan -> LoanResponse.builder()
                                .loanId(loan.getId())
                                .loanNumber(loan.getLoanNumber())
                                .loanType(loan.getLoanType())
                                .status(loan.getStatus())
                                .principalAmount(loan.getPrincipalAmount())
                                .outstandingAmount(loan.getOutstandingAmount())
                                .interestRate(loan.getInterestRate())
                                .build())
                        .toList())
                .page(pageable.getPageNumber())
                .size(pageable.getPageSize())
                .totalElements(page.getTotalElements())
                .build();
    }
}
