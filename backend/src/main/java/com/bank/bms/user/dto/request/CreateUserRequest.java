package com.bank.bms.user.dto.request;

import com.bank.bms.user.enum_.UserSource;
import com.bank.bms.user.enum_.UserType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateUserRequest {

    @NotNull
    private Long authUserId;

    @NotNull
    private UserType userType;

    @NotNull
    private UserSource source;
}
