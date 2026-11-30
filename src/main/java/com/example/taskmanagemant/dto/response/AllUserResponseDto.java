package com.example.taskmanagemant.dto.response;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AllUserResponseDto {
    String username;
    String email;
    String firstName;
    String lastName;
}
