package com.bank.bms.user.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.bms.user.dto.response.UserProfileResponse;
import com.bank.bms.user.service.UserProfileService;

@PreAuthorize("hasRole('CUSTOMER')")
@RestController
@RequestMapping("/api/v1/customer/profile")
public class CustomerUserController {

    private final UserProfileService profileService;

    public CustomerUserController(UserProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/{userId}")
    public UserProfileResponse getProfile(@PathVariable Long userId) {
        return profileService.getProfile(userId);
    }
}
