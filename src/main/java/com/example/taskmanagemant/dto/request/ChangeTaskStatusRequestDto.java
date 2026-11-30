package com.example.taskmanagemant.dto.request;

import com.example.taskmanagemant.entity.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class ChangeTaskStatusRequestDto {
    @NotNull(message = "Task status can not be null")
    TaskStatus taskStatus;
}
