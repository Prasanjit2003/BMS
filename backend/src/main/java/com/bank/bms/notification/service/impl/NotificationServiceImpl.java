package com.bank.bms.notification.service.impl;

import com.bank.bms.notification.audit.NotificationAuditService;
import com.bank.bms.notification.dto.request.BroadcastNotificationRequest;
import com.bank.bms.notification.dto.request.SendNotificationRequest;
import com.bank.bms.notification.dto.response.NotificationResponse;
import com.bank.bms.notification.entity.Notification;
import com.bank.bms.notification.enum_.NotificationStatus;
import com.bank.bms.notification.repository.NotificationRepository;
import com.bank.bms.notification.service.NotificationDispatchService;
import com.bank.bms.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationDispatchService notificationDispatchService;
    private final NotificationAuditService notificationAuditService;

    @Override
    public NotificationResponse sendNotification(SendNotificationRequest request) {

        Notification notification = Notification.builder()
                .userId(request.getUserId())
                .type(request.getType())
                .channel(request.getChannel())
                .priority(request.getPriority())
                .status(NotificationStatus.PENDING)
                .referenceId(request.getReferenceId())
                .createdAt(LocalDateTime.now())
                .build();

        Notification saved = notificationRepository.save(notification);

        notificationDispatchService.dispatch(saved);

        notificationAuditService.logAction(
                saved.getId(),
                saved.getUserId(),
                "NOTIFICATION_CREATED",
                0L,
                null
        );

        return NotificationResponse.builder()
                .notificationId(saved.getId())
                .type(saved.getType())
                .channel(saved.getChannel())
                .priority(saved.getPriority())
                .status(saved.getStatus())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    @Override
    public void broadcastNotification(BroadcastNotificationRequest request) {

        for (Long userId : request.getUserIds()) {

            sendNotification(
                    SendNotificationRequest.builder()
                            .userId(userId)
                            .type(request.getType())
                            .channel(request.getChannel())
                            .priority(request.getPriority())
                            .build()
            );
        }
    }
}
