package com.bank.bms.user.service;

import com.bank.bms.user.dto.request.UpdateUserProfileRequest;
import com.bank.bms.user.dto.response.UserProfileResponse;

public interface UserProfileService {

    UserProfileResponse getProfile(Long userId);

    UserProfileResponse updateProfile(Long userId, UpdateUserProfileRequest request);
}
