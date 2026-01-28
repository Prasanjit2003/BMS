package com.bank.bms.user.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserProfileResponse {

    private Long userId;
    private String firstName;
    private String lastName;
    private String gender;
    private String dateOfBirth;
    private String address;
    private String city;
    private String state;
    private String pincode;
}
