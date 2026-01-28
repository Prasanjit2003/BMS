package com.bank.bms.user.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PagedUserResponse {

    private List<UserResponse> users;
    private int page;
    private int size;
    private long totalElements;
}
