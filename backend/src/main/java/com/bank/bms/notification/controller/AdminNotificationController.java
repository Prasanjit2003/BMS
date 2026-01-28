package com.bank.bms.notification.controller;

import com.bank.bms.notification.dto.request.BroadcastNotificationRequest;
import com.bank.bms.notification.dto.request.NotificationTemplateRequest;
import com.bank.bms.notification.dto.response.NotificationTemplateResponse;
import com.bank.bms.notification.service.NotificationService;
import com.bank.bms.notification.service.NotificationTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/notifications")
@RequiredArgsConstructor
public class AdminNotificationController {

    private final NotificationService notificationService;
    private final NotificationTemplateService notificationTemplateService;

    @PostMapping("/broadcast")
    public void broadcast(
            @RequestBody BroadcastNotificationRequest request
    ) {
        notificationService.broadcastNotification(request);
    }

    @PostMapping("/templates")
    public NotificationTemplateResponse createTemplate(
            @RequestBody NotificationTemplateRequest request
    ) {
        return NotificationTemplateResponse.builder()
                .type(request.getType())
                .channel(request.getChannel())
                .subject(request.getSubject())
                .body(request.getBody())
                .active(request.getActive())
                .build();
    }
}
