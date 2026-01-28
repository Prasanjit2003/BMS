package com.bank.bms.auth.service.impl;

import com.bank.bms.auth.service.EmailService;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender sender;

    public EmailServiceImpl(JavaMailSender sender) {
        this.sender = sender;
    }

    @Override
    public void sendOtp(String email, String otp) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(email);
        msg.setSubject("Login OTP");
        msg.setText("Your OTP is: " + otp + "\n\nDo not share this OTP with anyone.");
        sender.send(msg);
    }

    @Override
    public void sendAccountActivated(String email) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(email);
        msg.setSubject("Account Activated");
        msg.setText(
                "Your account has been activated by the bank.\n\n" +
                "You can now log in using your registered credentials."
        );
        sender.send(msg);
    }

    @Override
    public void sendAccountRejected(String email) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(email);
        msg.setSubject("Account Rejected");
        msg.setText(
                "Your account registration has been rejected by the bank.\n\n" +
                "Please contact customer support for further assistance."
        );
        sender.send(msg);
    }
}
