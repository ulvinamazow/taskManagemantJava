package com.example.taskmanagemant.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@Setter
@ToString(exclude = "password")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    Integer id;
    @Column(name = "username", nullable = false, unique = true, length = 30)
    String username;
    @Column(name = "password", nullable = false, length = 60)
    String password;
    @Column(name = "email", length = 60, nullable = false, unique = true)
    String email;
    @Column(name = "first_name", length = 40, nullable = false)
    String firstName;
    @Column(name = "last_name", length = 40)
    String lastName;
    @Column(name = "isEnabled", nullable = false)
    boolean isEnabled = true;
}
