package com.example.taskmanagemant.converter;

import com.example.taskmanagemant.dto.request.UserCreateRequestDto;
import com.example.taskmanagemant.dto.request.UserUpdateRequestDto;
import com.example.taskmanagemant.dto.response.UserResponseDto;
import com.example.taskmanagemant.entity.UserEntity;
import org.apache.catalina.User;
import org.springframework.stereotype.Component;

@Component
public class UserConverter {
    public UserEntity toEntityFromUserCreateRequestDto(UserCreateRequestDto requestDto) {
        UserEntity entity = new UserEntity();
        entity.setUsername(requestDto.getUsername());
        entity.setEmail(requestDto.getEmail());
        entity.setFirstName(requestDto.getFirstName());
        entity.setLastName(requestDto.getLastName());

        return entity;
    }

    public UserResponseDto toUserResponseDtoFromUserEntity(UserEntity entity) {
        return new UserResponseDto(
                entity.getId(),
                entity.getUsername(),
                entity.getEmail(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.isEnabled()
        );
    }

    public void toUserEntityFromUserUpdateRequestDto(UserEntity entity, UserUpdateRequestDto requestDto) {
        entity.setUsername(requestDto.getUsername());
        entity.setEmail(requestDto.getEmail());
        entity.setFirstName(requestDto.getFirstName());
        entity.setLastName(requestDto.getLastName());
    }
}
