package com.bank.bms.auth.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.bms.auth.dto.request.LoginRequest;
import com.bank.bms.auth.dto.request.RegisterRequest;
import com.bank.bms.auth.dto.response.LoginResponse;
import com.bank.bms.auth.service.AuthService;
import com.bank.bms.auth.service.TokenService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService service;
    private final TokenService tokenService;

    public AuthController(AuthService service, TokenService tokenService) {
        this.service = service;
        this.tokenService = tokenService;
    }
    
    @PostMapping("/register")
    public void register(@Valid @RequestBody RegisterRequest request) {
        service.register(request);
    }

   @PostMapping("/login")
    public LoginResponse login(
            @Valid @RequestBody LoginRequest request,
            HttpServletRequest http) {

        return service.login(request, http);
    }

    @PostMapping("/logout")
    public void logout(@RequestHeader("Authorization") String token) {
        tokenService.revokeRefreshToken(token.replace("Bearer ", ""));
    }
}
