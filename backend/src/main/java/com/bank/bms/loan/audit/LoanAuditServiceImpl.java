package com.bank.bms.loan.audit;

import org.springframework.stereotype.Service;

@Service
public class LoanAuditServiceImpl implements LoanAuditService {

    private final LoanAuditRepository loanAuditRepository;

    public LoanAuditServiceImpl(LoanAuditRepository loanAuditRepository) {
        this.loanAuditRepository = loanAuditRepository;
    }

    @Override
    public void log(Long loanId, String action, String actor) {
        loanAuditRepository.save(
                LoanAuditLog.builder()
                        .loanId(loanId)
                        .action(action)
                        .actor(actor)
                        .build()
        );
    }
}
