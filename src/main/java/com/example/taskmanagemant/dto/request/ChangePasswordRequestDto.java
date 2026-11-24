package com.example.taskmanagemant.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChangePasswordRequestDto {
    @NotBlank
    String oldPassword;
    @NotBlank
    @Size(min = 6, max = 50)
    String newPassword;
}