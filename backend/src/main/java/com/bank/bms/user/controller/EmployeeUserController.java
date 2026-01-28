package com.bank.bms.user.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.bms.user.dto.request.SearchUserRequest;
import com.bank.bms.user.dto.response.PagedUserResponse;
import com.bank.bms.user.service.UserQueryService;

@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
@RestController
@RequestMapping("/api/v1/employee/users")
public class EmployeeUserController {

    private final UserQueryService queryService;

    public EmployeeUserController(UserQueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping
    public PagedUserResponse search(SearchUserRequest req, Pageable pageable) {
        return queryService.search(req, pageable);
    }
}
