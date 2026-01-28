package com.bank.bms.user.service;

import com.bank.bms.user.dto.request.SearchUserRequest;
import com.bank.bms.user.dto.response.PagedUserResponse;
import org.springframework.data.domain.Pageable;

public interface UserQueryService {

    PagedUserResponse search(SearchUserRequest request, Pageable pageable);
}
