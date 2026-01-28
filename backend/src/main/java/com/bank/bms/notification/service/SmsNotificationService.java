package com.bank.bms.notification.service;

public interface SmsNotificationService {

    void sendSms(
            String mobileNumber,
            String message
    );
}
