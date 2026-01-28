package com.bank.bms.notification.repository;

import com.bank.bms.notification.entity.NotificationPreference;
import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NotificationPreferenceRepository extends JpaRepository<NotificationPreference, Long> {

    Optional<NotificationPreference> findByUserIdAndTypeAndChannel(
            Long userId,
            NotificationType type,
            NotificationChannel channel
    );

    List<NotificationPreference> findByUserId(Long userId);
}
