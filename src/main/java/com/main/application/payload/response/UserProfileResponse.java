package com.main.application.payload.response;

import com.main.application.entity.Role;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class UserProfileResponse {
    private String firstName;
    private String lastName;
    private String otherName;
    private String gender;
    private String address;
    private String stateOfOrigin;
    private String accountNumber;
    private BigDecimal accountBalance;
    private String email;
    private Role role;
    private String phoneNumber;
    private String alternativePhoneNumber;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;
}
