package com.bank.bms.user.service.impl;

import com.bank.bms.user.dto.request.UpdateUserProfileRequest;
import com.bank.bms.user.dto.response.UserProfileResponse;
import com.bank.bms.user.entity.User;
import com.bank.bms.user.entity.UserProfile;
import com.bank.bms.user.exception.UserNotFoundException;
import com.bank.bms.user.repository.UserProfileRepository;
import com.bank.bms.user.repository.UserRepository;
import com.bank.bms.user.service.UserProfileService;
import org.springframework.stereotype.Service;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    private final UserRepository userRepository;
    private final UserProfileRepository profileRepository;

    public UserProfileServiceImpl(UserRepository userRepository,
                                  UserProfileRepository profileRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
    }

    @Override
    public UserProfileResponse getProfile(Long userId) {

        UserProfile profile = profileRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Profile not found"));

        return map(profile);
    }

    @Override
    public UserProfileResponse updateProfile(Long userId,
                                             UpdateUserProfileRequest req) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        UserProfile profile = profileRepository.findById(userId)
                .orElse(UserProfile.builder().user(user).build());

        profile.setFirstName(req.getFirstName());
        profile.setLastName(req.getLastName());
        profile.setGender(req.getGender());
        profile.setDateOfBirth(req.getDateOfBirth());
        profile.setAddress(req.getAddress());
        profile.setCity(req.getCity());
        profile.setState(req.getState());
        profile.setPincode(req.getPincode());

        return map(profileRepository.save(profile));
    }

    private UserProfileResponse map(UserProfile p) {
        return UserProfileResponse.builder()
                .userId(p.getUser().getId())
                .firstName(p.getFirstName())
                .lastName(p.getLastName())
                .gender(p.getGender())
                .dateOfBirth(p.getDateOfBirth())
                .address(p.getAddress())
                .city(p.getCity())
                .state(p.getState())
                .pincode(p.getPincode())
                .build();
    }
}
