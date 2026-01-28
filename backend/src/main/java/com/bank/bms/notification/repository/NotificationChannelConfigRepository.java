package com.bank.bms.notification.repository;

import com.bank.bms.notification.entity.NotificationChannelConfig;
import com.bank.bms.notification.enum_.NotificationChannel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NotificationChannelConfigRepository extends JpaRepository<NotificationChannelConfig, Long> {

    Optional<NotificationChannelConfig> findByChannelAndActiveTrue(NotificationChannel channel);

    boolean existsByChannel(NotificationChannel channel);
}
