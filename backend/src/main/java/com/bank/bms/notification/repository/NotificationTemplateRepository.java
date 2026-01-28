package com.bank.bms.notification.repository;

import com.bank.bms.notification.entity.NotificationTemplate;
import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NotificationTemplateRepository extends JpaRepository<NotificationTemplate, Long> {

    Optional<NotificationTemplate> findByTypeAndChannelAndActiveTrue(
            NotificationType type,
            NotificationChannel channel
    );

    boolean existsByTypeAndChannel(NotificationType type, NotificationChannel channel);
}
