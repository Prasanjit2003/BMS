package com.bank.bms.notification.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NotificationAuditServiceImpl implements NotificationAuditService {

    private final NotificationAuditRepository notificationAuditRepository;

    @Override
    public void logAction(
            Long notificationId,
            Long userId,
            String action,
            Long performedBy,
            String remarks
    ) {

        NotificationAuditLog auditLog = NotificationAuditLog.builder()
                .notificationId(notificationId)
                .userId(userId)
                .action(action)
                .performedBy(performedBy)
                .remarks(remarks)
                .createdAt(LocalDateTime.now())
                .build();

        notificationAuditRepository.save(auditLog);
    }
}
