package com.bank.bms.user.dto.request;

import com.bank.bms.user.enum_.UserStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateUserStatusRequest {

    @NotNull
    private UserStatus status;
}
