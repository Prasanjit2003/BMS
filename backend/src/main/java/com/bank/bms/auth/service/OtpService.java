package com.bank.bms.auth.service;

public interface OtpService {
    void generateOtp(String email);
    boolean verifyOtp(String email, String otp);
}
