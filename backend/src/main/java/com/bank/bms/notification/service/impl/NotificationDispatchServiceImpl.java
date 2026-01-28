package com.bank.bms.notification.service.impl;

import com.bank.bms.notification.audit.NotificationAuditService;
import com.bank.bms.notification.entity.Notification;
import com.bank.bms.notification.enum_.NotificationStatus;
import com.bank.bms.notification.repository.NotificationRepository;
import com.bank.bms.notification.service.EmailNotificationService;
import com.bank.bms.notification.service.NotificationDispatchService;
import com.bank.bms.notification.service.SmsNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NotificationDispatchServiceImpl implements NotificationDispatchService {

    private final EmailNotificationService emailNotificationService;
    private final SmsNotificationService smsNotificationService;
    private final NotificationRepository notificationRepository;
    private final NotificationAuditService notificationAuditService;

    @Override
    public void dispatch(Notification notification) {

        if (notification.getChannel().name().equals("EMAIL")) {
            emailNotificationService.sendEmail(
                    "user@email.com",
                    notification.getSubject(),
                    notification.getContent()
            );
        } else {
            smsNotificationService.sendSms(
                    "9999999999",
                    notification.getContent()
            );
        }

        notification.setStatus(NotificationStatus.SENT);
        notification.setSentAt(LocalDateTime.now());

        notificationRepository.save(notification);

        notificationAuditService.logAction(
                notification.getId(),
                notification.getUserId(),
                "NOTIFICATION_SENT",
                0L,
                null
        );
    }
}
