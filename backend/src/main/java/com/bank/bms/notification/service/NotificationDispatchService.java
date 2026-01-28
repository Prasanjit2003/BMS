package com.bank.bms.notification.service;

import com.bank.bms.notification.entity.Notification;

public interface NotificationDispatchService {

    void dispatch(Notification notification);
}
