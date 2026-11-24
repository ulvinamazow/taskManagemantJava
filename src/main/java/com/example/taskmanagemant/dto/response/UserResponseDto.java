package com.example.taskmanagemant.dto.response;

public class UserResponseDto {
    Integer id;
    String username;
    String email;
    String firstName;
    String lastName;
    boolean enabled;

    public UserResponseDto(Integer id, String username, String email, String firstName, String lastName, boolean enabled) {
    }
}
