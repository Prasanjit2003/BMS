package com.bank.bms.user.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfile {

    @Id
    private Long userId;

    private String firstName;
    private String lastName;
    private String gender;
    private String dateOfBirth;

    private String address;
    private String city;
    private String state;
    private String pincode;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;
}
