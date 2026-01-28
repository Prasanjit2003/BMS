package com.bank.bms.fraud.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class FraudAuditServiceImpl implements FraudAuditService {

    private final FraudAuditRepository fraudAuditRepository;

    @Override
    public void logAction(
            Long fraudCaseId,
            Long userId,
            String action,
            Long performedBy,
            String remarks
    ) {

        FraudAuditLog auditLog = FraudAuditLog.builder()
                .fraudCaseId(fraudCaseId)
                .userId(userId)
                .action(action)
                .performedBy(performedBy)
                .remarks(remarks)
                .createdAt(LocalDateTime.now())
                .build();

        fraudAuditRepository.save(auditLog);
    }
}
