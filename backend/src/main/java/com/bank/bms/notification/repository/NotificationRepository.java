package com.bank.bms.notification.repository;

import com.bank.bms.notification.entity.Notification;
import com.bank.bms.notification.enum_.NotificationStatus;
import com.bank.bms.notification.enum_.NotificationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUserId(Long userId);

    List<Notification> findByUserIdAndStatus(Long userId, NotificationStatus status);

    List<Notification> findByType(NotificationType type);

    List<Notification> findByStatus(NotificationStatus status);
}
