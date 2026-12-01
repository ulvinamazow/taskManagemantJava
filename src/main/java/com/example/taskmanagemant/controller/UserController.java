package com.example.taskmanagemant.controller;

import com.example.taskmanagemant.dto.request.ChangePasswordRequestDto;
import com.example.taskmanagemant.dto.request.UserCreateRequestDto;
import com.example.taskmanagemant.dto.request.UserUpdateRequestDto;
import com.example.taskmanagemant.dto.response.UserPageResponse;
import com.example.taskmanagemant.dto.response.UserResponseDto;
import com.example.taskmanagemant.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto saveUser(@Valid @RequestBody UserCreateRequestDto request) {
        return service.saveUser(request);
    }

    @GetMapping("/{id}")
    public UserResponseDto getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public UserPageResponse<UserResponseDto> getAll(
            @RequestParam(defaultValue = "0", required = false) int pageNumber,
            @RequestParam(defaultValue = "10", required = false) int pageSize
    ) {
        return service.getAll(pageNumber, pageSize);
    }

    @PutMapping("/{id}")
    public UserResponseDto update(@PathVariable Integer id,
                               @Valid @RequestBody UserUpdateRequestDto request) {
        return service.updateUser(id, request);
    }

    @PatchMapping("/{id}/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void changePassword(@PathVariable Integer id,
                               @Valid @RequestBody ChangePasswordRequestDto request) {
        service.changePassword(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.deleteUser(id);
    }

    @PatchMapping("/{id}/activate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void activate(@PathVariable Integer id) {
        service.activateUser(id);
    }
}
