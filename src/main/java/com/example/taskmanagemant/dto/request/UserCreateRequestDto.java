package com.example.taskmanagemant.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreateRequestDto{
        @NotBlank @Size(min = 3, max = 30)
        String username;
        @NotBlank @Size(min = 6, max = 50)
        String password;
        @NotBlank @Email @Size(max = 60)
        String email;
        @NotBlank @Size(max = 40)
        String firstName;
        @Size(max = 40)
        String lastName;
}