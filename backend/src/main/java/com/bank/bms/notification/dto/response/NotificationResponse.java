package com.bank.bms.notification.dto.response;

import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationPriority;
import com.bank.bms.notification.enum_.NotificationStatus;
import com.bank.bms.notification.enum_.NotificationType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationResponse {

    private Long notificationId;

    private NotificationType type;

    private NotificationChannel channel;

    private NotificationPriority priority;

    private NotificationStatus status;

    private String subject;

    private String content;

    private LocalDateTime createdAt;

    private LocalDateTime sentAt;
}
