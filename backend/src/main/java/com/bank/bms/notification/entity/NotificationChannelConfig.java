package com.bank.bms.notification.entity;

import com.bank.bms.notification.enum_.NotificationChannel;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "notification_channel_configs",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_notification_channel",
                        columnNames = {"channel"}
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationChannelConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "channel", nullable = false, length = 20)
    private NotificationChannel channel;

    @Column(name = "provider_name", nullable = false, length = 100)
    private String providerName;

    @Column(name = "configuration", nullable = false, length = 4000)
    private String configuration;

    @Column(name = "active", nullable = false)
    private boolean active;
}
