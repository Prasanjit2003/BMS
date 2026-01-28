package com.bank.bms.auth.service.impl;

import com.bank.bms.auth.exception.OtpExpiredException;
import com.bank.bms.auth.service.EmailService;
import com.bank.bms.auth.service.OtpService;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
public class OtpServiceImpl implements OtpService {

    private static final int MAX_ATTEMPTS = 3;

    private final StringRedisTemplate redis;
    private final EmailService emailService;

    public OtpServiceImpl(StringRedisTemplate redis,
                          EmailService emailService) {
        this.redis = redis;
        this.emailService = emailService;
    }

    @Override
    public void generateOtp(String email) {
        String otp = String.valueOf(new Random().nextInt(900000) + 100000);
        redis.opsForValue().set("OTP:" + email, otp, 5, TimeUnit.MINUTES);
        redis.opsForValue().set("OTP_ATTEMPT:" + email, "0", 5, TimeUnit.MINUTES);
        emailService.sendOtp(email, otp);
    }

    @Override
    public boolean verifyOtp(String email, String otp) {

        String key = "OTP:" + email;
        String attemptKey = "OTP_ATTEMPT:" + email;

        String stored = redis.opsForValue().get(key);
        if (stored == null) {
            throw new OtpExpiredException("OTP expired");
        }

        int attempts = Integer.parseInt(redis.opsForValue().get(attemptKey));
        if (attempts >= MAX_ATTEMPTS) {
            redis.delete(key);
            throw new OtpExpiredException("OTP attempt limit exceeded");
        }

        if (!stored.equals(otp)) {
            redis.opsForValue().increment(attemptKey);
            return false;
        }

        /* Invalidate OTP after success */
        redis.delete(key);
        redis.delete(attemptKey);
        return true;
    }
}
