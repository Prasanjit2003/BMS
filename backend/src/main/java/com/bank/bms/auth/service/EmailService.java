package com.bank.bms.auth.service;

public interface EmailService {

    void sendOtp(String email, String otp);

    void sendAccountActivated(String email);

    void sendAccountRejected(String email);
}
