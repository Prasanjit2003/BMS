package com.bank.bms.notification.audit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationAuditRepository extends JpaRepository<NotificationAuditLog, Long> {

    List<NotificationAuditLog> findByUserId(Long userId);

    List<NotificationAuditLog> findByNotificationId(Long notificationId);

    List<NotificationAuditLog> findByPerformedBy(Long performedBy);
}
