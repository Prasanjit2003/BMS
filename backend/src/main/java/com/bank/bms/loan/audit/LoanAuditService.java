package com.bank.bms.loan.audit;

public interface LoanAuditService {

    void log(Long loanId, String action, String actor);
}
