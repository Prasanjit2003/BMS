package com.bank.bms.notification.controller;

import com.bank.bms.notification.dto.request.UpdateNotificationPreferenceRequest;
import com.bank.bms.notification.dto.response.NotificationPreferenceResponse;
import com.bank.bms.notification.dto.response.PagedNotificationResponse;
import com.bank.bms.notification.dto.request.NotificationSearchRequest;
import com.bank.bms.notification.service.NotificationPreferenceService;
import com.bank.bms.notification.service.NotificationQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer/notifications")
@RequiredArgsConstructor
public class CustomerNotificationController {

    private final NotificationQueryService notificationQueryService;
    private final NotificationPreferenceService notificationPreferenceService;

    @PostMapping("/search")
    public PagedNotificationResponse searchMyNotifications(
            @RequestBody NotificationSearchRequest request,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return notificationQueryService.searchNotifications(request, page, size);
    }

    @GetMapping("/preferences/{userId}")
    public List<NotificationPreferenceResponse> getPreferences(
            @PathVariable Long userId
    ) {
        return notificationPreferenceService.getUserPreferences(userId);
    }

    @PutMapping("/preferences")
    public NotificationPreferenceResponse updatePreference(
            @RequestBody UpdateNotificationPreferenceRequest request
    ) {
        return notificationPreferenceService.updatePreference(request);
    }
}
