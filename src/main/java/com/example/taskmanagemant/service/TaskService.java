package com.example.taskmanagemant.service;

import com.example.taskmanagemant.converter.TaskConverter;
import com.example.taskmanagemant.dto.request.ChangeTaskStatusRequestDto;
import com.example.taskmanagemant.dto.response.PageResponseDto;
import com.example.taskmanagemant.dto.request.UpdateTaskRequestDto;
import com.example.taskmanagemant.dto.response.AllTaskResponseDto;
import com.example.taskmanagemant.dto.response.TaskResponseDto;
import com.example.taskmanagemant.entity.TaskEntity;
import com.example.taskmanagemant.entity.UserEntity;
import com.example.taskmanagemant.entity.enums.TaskPriority;
import com.example.taskmanagemant.entity.enums.TaskStatus;
import com.example.taskmanagemant.exception.*;
import com.example.taskmanagemant.repository.TaskRepository;
import com.example.taskmanagemant.dto.request.AddTaskRequestDto;
import com.example.taskmanagemant.specification.TaskSpecification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class TaskService {
    private final TaskRepository repository;
    private final TaskConverter converter;
    private final UserService service;

    public TaskService(TaskRepository repository, TaskConverter converter, UserService service) {
        this.repository = repository;
        this.converter = converter;
        this.service = service;
    }

    @Transactional(readOnly = true)
    public PageResponseDto<AllTaskResponseDto> getAll(
            int pageNumber,
            int pageSize,
            TaskStatus taskStatus,
            TaskPriority taskPriority
    ) {
        Pageable pageable = PageRequest.of(
                pageNumber,
                pageSize,
                Sort.by(Sort.Direction.DESC, "id")
        );

        Specification<TaskEntity> specification = Specification.allOf(
                TaskSpecification.isActive(),
                TaskSpecification.hasTaskPriority(taskPriority),
                TaskSpecification.hasTaskStatus(taskStatus)
        );


        Page<TaskEntity> page = repository.findAll(specification, pageable);

        List<AllTaskResponseDto> elements = page.getContent()
                .stream()
                .map(converter::toAllTasksResponseDtoFromEntity)
                .toList();

        return new PageResponseDto<>(
                elements,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.hasNext()
        );
    }

    public void changeAssignee(Integer id, Integer newAssigneeId) {
        TaskEntity taskEntity = getEntityByID(id);

        if (taskEntity.getAssignee().getId().equals(newAssigneeId)) {
            throw new InvalidTaskAssignmentException("Invalid task assignment");
        }

        if (taskEntity.getTaskStatus().equals(TaskStatus.DONE) || !taskEntity.getStatus()) {
            throw new InvalidTaskModificationException("Invalid task modification");
        }

        UserEntity userEntity = service.getUserEntityById(newAssigneeId);

        taskEntity.setAssignee(userEntity);

        repository.save(taskEntity);
    }

    public void changeTaskStatus(Integer id, ChangeTaskStatusRequestDto requestDto) {
        TaskEntity taskEntity = getEntityByID(id);

        if (taskEntity.getTaskStatus().equals(TaskStatus.DONE) || !taskEntity.getStatus()) {
            throw new InvalidTaskModificationException("Invalid task modification");
        }
    }

    @Transactional(readOnly = true)
    public TaskResponseDto getById(Integer id) {
        TaskEntity taskEntity = getEntityByID(id);
        return converter.toTaskResponseDtoFromEntity(taskEntity);
    }

    public void saveTask(AddTaskRequestDto requestDto) {
        log.debug("Task saving, title={}", requestDto.getTitle());

        UserEntity createdBy = service.getUserEntityById(requestDto.getCreatedBy());
        UserEntity assignee = service.getUserEntityById(requestDto.getAssigneeId());

        if (repository.existsByTitleIgnoreCase(requestDto.getTitle())) {
            log.warn("Task already exists, title={}", requestDto.getTitle());
            throw new TaskAlreadyExistsException("Task already exists");
        }

        TaskEntity convertedEntity = converter.toEntityFromAddTaskRequestDto(requestDto);
        convertedEntity.setCreatedBy(createdBy);
        convertedEntity.setAssignee(assignee);

        TaskEntity entity = repository.save(convertedEntity);

        log.info("Task created, id={}", entity.getId());
    }

    public void deleteById(Integer id) {
        log.debug("Task deleting, id={}", id);
        TaskEntity taskEntity = getEntityByID(id);
        if(taskEntity.getStatus().equals(false)) {
            log.warn("Task already deleted, id={}", id);
            throw new TaskAlreadyDeletedException("Task already deleted");
        }
        taskEntity.setStatus(false);
        repository.save(taskEntity);
        log.info("Task deleted, id={}", id);
    }

    public void updateTask(Integer id, UpdateTaskRequestDto requestDto) {
        log.debug("Task updating, id={}", id);
        TaskEntity entity = getEntityByID(id);
        if (repository.existsByTitleIgnoreCaseAndIdNot(requestDto.getTitle(), id)) {
            log.warn("Task already exists, id={}, title={}", id, requestDto.getTitle());
            throw new TaskAlreadyExistsException("Invalid task modification");
        }

        if (entity.getStatus().equals(false) || entity.getTaskStatus().equals(TaskStatus.DONE)) {
            log.warn("Task modification failed, id={}, status={}, taskStatus={}", id,
                    entity.getStatus(), entity.getTaskStatus());
            throw new InvalidTaskModificationException("Invalid task modification");
        }

        repository.save(converter.toEntityFromUpdateTaskRequestDto(entity, requestDto));
        log.info("Task updated, id={}", id);
    }

    private TaskEntity getEntityByID(Integer id) {
        return repository.findByIdAndStatusTrue(id)
                .orElseThrow(() -> {
                    log.warn("Task not found, id={}", id);
                    return new TaskNotFoundException("Task not found");
                });
    }
}
