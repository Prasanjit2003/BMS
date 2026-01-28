package com.bank.bms.auth.event;

public enum AuthEventType {
	USER_REGISTERED,
    LOGIN_SUCCESS,
    LOGIN_FAILED,
    OTP_SENT,
    OTP_FAILED,
    ACCOUNT_LOCKED,
    LOGOUT,
    TOKEN_REFRESHED
}
