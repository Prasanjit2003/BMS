package com.bank.bms.notification.service;

import com.bank.bms.notification.dto.request.BroadcastNotificationRequest;
import com.bank.bms.notification.dto.request.SendNotificationRequest;
import com.bank.bms.notification.dto.response.NotificationResponse;

public interface NotificationService {

    NotificationResponse sendNotification(SendNotificationRequest request);

    void broadcastNotification(BroadcastNotificationRequest request);
}
