package com.example.taskmanagemant.service;

import com.example.taskmanagemant.converter.UserConverter;
import com.example.taskmanagemant.dto.request.ChangePasswordRequestDto;
import com.example.taskmanagemant.dto.request.UserCreateRequestDto;
import com.example.taskmanagemant.dto.request.UserUpdateRequestDto;
import com.example.taskmanagemant.dto.response.UserPageResponse;
import com.example.taskmanagemant.dto.response.UserResponseDto;
import com.example.taskmanagemant.entity.UserEntity;
import com.example.taskmanagemant.exception.*;
import com.example.taskmanagemant.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserService {
    private final UserRepository repository;
    private final UserConverter converter;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, UserConverter converter, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.converter = converter;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDto saveUser(UserCreateRequestDto request) {
        String username = request.getUsername().trim().toLowerCase();
        String email = request.getEmail().trim().toLowerCase();

        if (repository.existsByUsername(username)) {
            throw new UserAlreadyExistsException("username already exists: ", request.getUsername());
        }

        if (repository.existsByEmail(email)) {
            throw new UserAlreadyExistsException("email already exists: ", request.getEmail());
        }

        UserEntity entity = converter.toEntityFromUserCreateRequestDto(request);
        entity.setPassword(passwordEncoder.encode(request.getPassword()));
        return converter.toUserResponseDtoFromUserEntity(repository.save(entity));
    }

    public UserResponseDto getById(Integer id) {
        return converter.toUserResponseDtoFromUserEntity(getActiveUser(id));
    }

    public UserPageResponse<UserResponseDto> getAll(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(
                pageNumber,
                pageSize,
                Sort.by(Sort.Direction.DESC, "id"));

        Page<UserResponseDto> page = repository
                .findAllByIsEnabledTrue(pageable)
                .map(converter::toUserResponseDtoFromUserEntity);

        return UserPageResponse.of(page);
    }

    public UserResponseDto updateUser(Integer id, UserUpdateRequestDto request) {
        UserEntity entity = getActiveUser(id);


        String username = request.getUsername().trim().toLowerCase();
        String email = request.getEmail().trim().toLowerCase();

        if (repository.existsByUsernameAndIdNot(username, id)) {
            throw new UserAlreadyExistsException("username", request.getUsername());
        }

        if (repository.existsByEmailAndIdNot(email, id)) {
            throw new UserAlreadyExistsException("email", request.getEmail());
        }

        converter.toUserEntityFromUserUpdateRequestDto(entity, request);

        return converter.toUserResponseDtoFromUserEntity(entity);
    }


    public void changePassword(Integer id, ChangePasswordRequestDto request) {
        UserEntity entity = getActiveUser(id);

        if (!passwordEncoder.matches(request.getOldPassword(), entity.getPassword())) {
            throw new InvalidPasswordException("Old password is incorrect");
        }
        entity.setPassword(passwordEncoder.encode(request.getNewPassword()));
    }


    public void deleteUser(Integer Id) {
        getActiveUser(Id).setEnabled(false);
    }


    public void activateUser(Integer id) {
        UserEntity entity = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        if (entity.isEnabled()) {
            throw new UserAlreadyActivateException("User already activate");
        }
        entity.setEnabled(true);
    }
    private UserEntity getActiveUser(Integer id) {
         return repository.findByIdAndIsEnabledTrue(id)
                .orElseThrow(() -> new UserAlreadyDeactiveteException(id));
    }
    protected UserEntity getUserEntityById(Integer id) {
        return repository.findByIdAndIsEnabledTrue(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }
}
