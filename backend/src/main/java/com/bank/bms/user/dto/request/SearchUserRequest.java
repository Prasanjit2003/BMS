package com.bank.bms.user.dto.request;

import com.bank.bms.user.enum_.UserStatus;
import lombok.Data;

@Data
public class SearchUserRequest {
    private UserStatus status;
}
