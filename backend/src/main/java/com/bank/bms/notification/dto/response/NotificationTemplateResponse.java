package com.bank.bms.notification.dto.response;

import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationType;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationTemplateResponse {

    private Long templateId;

    private NotificationType type;

    private NotificationChannel channel;

    private String subject;

    private String body;

    private boolean active;
}
