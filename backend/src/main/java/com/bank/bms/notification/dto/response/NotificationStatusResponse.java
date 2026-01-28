package com.bank.bms.notification.dto.response;

import com.bank.bms.notification.enum_.NotificationStatus;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationStatusResponse {

    private Long notificationId;

    private NotificationStatus status;
}
