package com.ailearning.userservice.dto.request;

import com.ailearning.userservice.enums.Role;
import com.ailearning.userservice.enums.UserStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateUserRequest {

    @Size(max = 50)
    private String firstName;

    @Size(max = 50)
    private String lastName;

    @Email
    private String email;

    private String contactNumber;

    private Role role;

    private UserStatus accountStatus;

    private String preferredSubjects;

    private String currentPassword;

    private String password;

    private String avatarUrl;

    private String bio;

    private String qualifications;

    private String skills;

    private Integer experienceYears;

    private String portfolioUrl;

    private String verificationDocuments;
}
