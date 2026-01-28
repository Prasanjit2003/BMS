package com.bank.bms.user.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.bms.user.dto.request.CreateUserRequest;
import com.bank.bms.user.dto.request.UpdateUserStatusRequest;
import com.bank.bms.user.dto.response.UserResponse;
import com.bank.bms.user.enum_.UserStatus;
import com.bank.bms.user.service.UserService;

import jakarta.validation.Valid;

@PreAuthorize("hasRole('ADMIN')")
@RestController
@RequestMapping("/api/v1/admin/users")
public class AdminUserController {

    private final UserService service;

    public AdminUserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public UserResponse create(@Valid @RequestBody CreateUserRequest req,
                               @RequestHeader("X-Actor") String actor) {
        return service.createUser(req, actor);
    }

    @PatchMapping("/{id}/status")
    public UserResponse updateStatus(@PathVariable Long id,
                                     @RequestBody UpdateUserStatusRequest req,
                                     @RequestHeader("X-Actor") String actor) {
        return service.updateStatus(id, req, actor);
    }
    
    @PutMapping("/{userId}/activate")
    public UserResponse activateUser(
            @PathVariable Long userId,
            @RequestHeader("X-Actor") String actor
    ) {
        UpdateUserStatusRequest request = new UpdateUserStatusRequest();
        request.setStatus(UserStatus.ACTIVE);
        return service.updateStatus(userId, request, actor);
    }
    
    @PutMapping("/{userId}/reject")
    public UserResponse rejectUser(
            @PathVariable Long userId,
            @RequestHeader("X-Actor") String actor
    ) {
        UpdateUserStatusRequest request = new UpdateUserStatusRequest();
        request.setStatus(UserStatus.BLOCKED);
        return service.updateStatus(userId, request, actor);
    }

}
