package com.bank.bms.user.service.impl;

import com.bank.bms.user.dto.request.SearchUserRequest;
import com.bank.bms.user.dto.response.PagedUserResponse;
import com.bank.bms.user.dto.response.UserResponse;
import com.bank.bms.user.entity.User;
import com.bank.bms.user.repository.UserRepository;
import com.bank.bms.user.service.UserQueryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class UserQueryServiceImpl implements UserQueryService {

    private final UserRepository userRepository;

    public UserQueryServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public PagedUserResponse search(SearchUserRequest request, Pageable pageable) {

        Page<User> page;

        if (request.getStatus() != null) {
            page = userRepository.findByStatusAndDeletedFalse(
                    request.getStatus(), pageable);
        } else {
            page = userRepository.findByDeletedFalse(pageable);
        }

        return PagedUserResponse.builder()
                .users(page.getContent().stream()
                        .map(this::map)
                        .collect(Collectors.toList()))
                .page(pageable.getPageNumber())
                .size(pageable.getPageSize())
                .totalElements(page.getTotalElements())
                .build();
    }

    private UserResponse map(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .authUserId(user.getAuthUserId())
                .userType(user.getUserType())
                .status(user.getStatus())
                .source(user.getSource())
                .build();
    }
}
