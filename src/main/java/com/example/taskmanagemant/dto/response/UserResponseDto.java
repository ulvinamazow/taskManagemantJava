package com.example.taskmanagemant.dto.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserResponseDto {
    Integer id;
    String username;
    String email;
    String firstName;
    String lastName;
    boolean enabled;
}
