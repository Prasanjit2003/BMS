package com.bank.bms.notification.dto.response;

import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationType;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationPreferenceResponse {

    private NotificationType type;

    private NotificationChannel channel;

    private boolean enabled;
}
