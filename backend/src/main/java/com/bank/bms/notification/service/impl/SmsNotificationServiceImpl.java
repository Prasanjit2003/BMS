package com.bank.bms.notification.service.impl;

import com.bank.bms.notification.service.SmsNotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SmsNotificationServiceImpl implements SmsNotificationService {

    @Override
    public void sendSms(String mobileNumber, String message) {
        log.info("SMS sent to={}", mobileNumber);
    }
}
