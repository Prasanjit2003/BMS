package com.bank.bms.user.service;

import com.bank.bms.auth.enum_.AuthRole;
import com.bank.bms.user.dto.request.CreateUserRequest;
import com.bank.bms.user.dto.request.UpdateUserStatusRequest;
import com.bank.bms.user.dto.response.UserResponse;

public interface UserService {

    UserResponse createUser(CreateUserRequest request, String actor);

    UserResponse updateStatus(Long userId, UpdateUserStatusRequest request, String actor);

    void softDelete(Long userId, String actor);
    
}
