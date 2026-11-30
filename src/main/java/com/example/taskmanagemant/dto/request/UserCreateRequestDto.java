package com.example.taskmanagemant.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreateRequestDto{
        @NotNull(message = "Username can not be null")
        @Size(min = 3, max = 30, message = "username must be greater than 3 and less than 30")
        String username;
        @NotBlank(message = "Password can not be null")
        @Size(min = 6, max = 50)
        String password;
        @NotBlank(message = "Email can not be null")
        @Email
        @Size(max = 60, message = "Email is very long")
        String email;
        @NotBlank(message = "FirstName can not be null")
        @Size(max = 40, message = "FirstName is very long")
        String firstName;
        @Size(max = 40, message = "LastName is very long")
        String lastName;
}