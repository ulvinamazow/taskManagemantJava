package com.example.taskmanagemant.service;

import com.example.taskmanagemant.converter.UserConverter;
import com.example.taskmanagemant.dto.request.ChangePasswordRequestDto;
import com.example.taskmanagemant.dto.request.UserCreateRequestDto;
import com.example.taskmanagemant.dto.request.UserUpdateRequestDto;
import com.example.taskmanagemant.dto.response.AllTaskResponseDto;
import com.example.taskmanagemant.dto.response.PageResponseDto;
import com.example.taskmanagemant.dto.response.UserPageResponse;
import com.example.taskmanagemant.dto.response.UserResponseDto;
import com.example.taskmanagemant.entity.UserEntity;
import com.example.taskmanagemant.exception.InvalidPasswordException;
import com.example.taskmanagemant.exception.UserAlreadyExistsException;
import com.example.taskmanagemant.exception.UserNotFoundException;
import com.example.taskmanagemant.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class UserService {
    private final UserRepository repository;
    private final UserConverter converter;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, UserConverter converter, UserConverter converter1, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.converter = converter;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDto saveUser(UserCreateRequestDto request) {
        if (repository.existsByUsername(request.getUsername())) {
            throw new UserAlreadyExistsException("username", request.getUsername());
        }

        if (repository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("email", request.getEmail());
        }

        UserEntity entity = converter.toEntityFromUserCreateRequestDto(request);
        entity.setPassword(passwordEncoder.encode(request.getPassword()));
        return converter.toUserResponseDtoFromUserEntity(repository.save(entity));
    }

    public UserResponseDto getById(Integer Id) {
        return converter.toUserResponseDtoFromUserEntity(findActiveUser(Id));
    }

    public UserPageResponse<UserResponseDto> getAll(Pageable pageable) {
        return UserPageResponse.of(
                repository.findAllByEnabledTrue(pageable).map(converter::toUserResponseDtoFromUserEntity)
        );
    }

    public UserResponseDto updateUser(Integer Id, UserUpdateRequestDto request) {
        UserEntity entity = findActiveUser(Id);

        if (repository.existsByUsernameAndIdNot(request.getUsername(), Id)) {
            throw new UserAlreadyExistsException("username", request.getUsername());
        }

        if (repository.existsByEmailAndIdNot(request.getEmail(), Id)) {
            throw new UserAlreadyExistsException("email", request.getEmail());
        }

        converter.toUserEntityFromUserUpdateRequestDto(entity, request);

        return converter.toUserResponseDtoFromUserEntity(entity);
    }

    public void changePassword(Integer Id, ChangePasswordRequestDto request) {
        UserEntity entity = findActiveUser(Id);

        if (!passwordEncoder.matches(request.getOldPassword(), entity.getPassword())) {
            throw new InvalidPasswordException("Old password is incorrect");
        }
        entity.setPassword(passwordEncoder.encode(request.getNewPassword()));
    }

    @Transactional
    public void deleteUser(Integer Id) {
        findActiveUser(Id).setEnabled(false);
    }

    public void activateUser(Integer Id) {
        UserEntity entity = repository.findById(Id)
                .orElseThrow(() -> new UserNotFoundException(Id));
        entity.setEnabled(true);
    }
    private UserEntity findActiveUser(Integer id) {
        return repository.findByIdAndEnabledTrue(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }
}
