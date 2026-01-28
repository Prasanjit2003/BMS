package com.bank.bms.notification.dto.request;

import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateNotificationPreferenceRequest {

    @NotNull
    private Long userId;

    @NotNull
    private NotificationType type;

    @NotNull
    private NotificationChannel channel;

    @NotNull
    private Boolean enabled;
}
