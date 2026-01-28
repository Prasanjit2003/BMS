package com.bank.bms.auth.exception;

public class OtpExpiredException extends RuntimeException {
    public OtpExpiredException(String msg) {
        super(msg);
    }
}
