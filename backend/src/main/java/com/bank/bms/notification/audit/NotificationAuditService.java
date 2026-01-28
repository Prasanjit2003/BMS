package com.bank.bms.notification.audit;

public interface NotificationAuditService {

    void logAction(
            Long notificationId,
            Long userId,
            String action,
            Long performedBy,
            String remarks
    );
}
