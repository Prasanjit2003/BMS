package com.bank.bms.notification.dto.request;

import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationPriority;
import com.bank.bms.notification.enum_.NotificationTriggerSource;
import com.bank.bms.notification.enum_.NotificationType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SendNotificationRequest {

    @NotNull
    private Long userId;

    @NotNull
    private NotificationType type;

    @NotNull
    private NotificationChannel channel;

    @NotNull
    private NotificationPriority priority;

    @NotNull
    private NotificationTriggerSource triggerSource;

    private String referenceId;

    private Map<String, Object> templateVariables;
}
