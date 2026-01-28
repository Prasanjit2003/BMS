package com.bank.bms.notification.entity;

import com.bank.bms.notification.enum_.NotificationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "notification_logs",
        indexes = {
                @Index(name = "idx_notification_log_notification", columnList = "notification_id"),
                @Index(name = "idx_notification_log_status", columnList = "status")
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "notification_id", nullable = false)
    private Long notificationId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private NotificationStatus status;

    @Column(name = "provider_response", length = 2000)
    private String providerResponse;

    @Column(name = "attempt_count", nullable = false)
    private int attemptCount;

    @Column(name = "logged_at", nullable = false)
    private LocalDateTime loggedAt;
}
