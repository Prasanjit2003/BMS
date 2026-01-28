package com.bank.bms.auth.service;

import com.bank.bms.auth.dto.request.LoginRequest;
import com.bank.bms.auth.dto.request.RegisterRequest;
import com.bank.bms.auth.dto.response.LoginResponse;

import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {

    LoginResponse login(LoginRequest request, HttpServletRequest http);
    
    void register(RegisterRequest request);
}
