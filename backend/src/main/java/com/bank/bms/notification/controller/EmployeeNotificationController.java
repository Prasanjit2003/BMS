package com.bank.bms.notification.controller;

import com.bank.bms.notification.dto.request.SendNotificationRequest;
import com.bank.bms.notification.dto.response.NotificationResponse;
import com.bank.bms.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee/notifications")
@RequiredArgsConstructor
public class EmployeeNotificationController {

    private final NotificationService notificationService;

    @PostMapping("/send")
    public NotificationResponse sendNotification(
            @RequestBody SendNotificationRequest request
    ) {
        return notificationService.sendNotification(request);
    }
}
