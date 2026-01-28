package com.bank.bms.notification.repository;

import com.bank.bms.notification.entity.NotificationLog;
import com.bank.bms.notification.enum_.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationLogRepository extends JpaRepository<NotificationLog, Long> {

    List<NotificationLog> findByNotificationId(Long notificationId);

    List<NotificationLog> findByStatus(NotificationStatus status);
}
