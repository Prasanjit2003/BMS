package com.bank.bms.notification.service;

import com.bank.bms.notification.dto.request.NotificationSearchRequest;
import com.bank.bms.notification.dto.response.PagedNotificationResponse;

public interface NotificationQueryService {

    PagedNotificationResponse searchNotifications(
            NotificationSearchRequest request,
            int page,
            int size
    );
}
