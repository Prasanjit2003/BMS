package com.bank.bms.notification.dto.request;

import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationStatus;
import com.bank.bms.notification.enum_.NotificationType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationSearchRequest {

    private Long userId;

    private NotificationType type;

    private NotificationChannel channel;

    private NotificationStatus status;

    private LocalDateTime fromDate;

    private LocalDateTime toDate;
}
