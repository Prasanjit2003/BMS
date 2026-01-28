package com.bank.bms.user.dto.response;

import com.bank.bms.user.enum_.UserSource;
import com.bank.bms.user.enum_.UserStatus;
import com.bank.bms.user.enum_.UserType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {

    private Long id;
    private Long authUserId;
    private UserType userType;
    private UserStatus status;
    private UserSource source;
}
