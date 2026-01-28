package com.bank.bms.user.dto.request;

import lombok.Data;

@Data
public class UpdateUserProfileRequest {

    private String firstName;
    private String lastName;
    private String gender;
    private String dateOfBirth;
    private String address;
    private String city;
    private String state;
    private String pincode;
}
