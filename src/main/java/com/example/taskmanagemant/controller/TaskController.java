package com.example.taskmanagemant.controller;
import com.example.taskmanagemant.dto.response.PageResponseDto;
import com.example.taskmanagemant.dto.request.AddTaskRequestDto;
import com.example.taskmanagemant.dto.request.UpdateTaskRequestDto;
import com.example.taskmanagemant.dto.response.AllTaskResponseDto;
import com.example.taskmanagemant.dto.response.TaskResponseDto;
import com.example.taskmanagemant.entity.enums.TaskPriority;
import com.example.taskmanagemant.entity.enums.TaskStatus;
import com.example.taskmanagemant.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_USER')")
    public PageResponseDto<AllTaskResponseDto> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) TaskStatus taskStatus,
            @RequestParam(required = false) TaskPriority taskPriority
            ) {
        return service.getAll(pageNumber, pageSize, taskStatus, taskPriority);
    }

    @GetMapping("/{id}")
    public TaskResponseDto getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void saveTask(@RequestBody @Valid AddTaskRequestDto requestDto) {
        service.saveTask(requestDto);
    }

    @PatchMapping("/assignee/{id}/{assigneeId}")
    public void changeAssignee(
            @PathVariable Integer id,
            @PathVariable Integer assigneeId
    ) {
        service.changeAssignee(id, assigneeId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Integer id) {
        service.deleteById(id);
    }

    @PutMapping("/{id}")
    public void updateTask(@PathVariable Integer id,
                           @RequestBody @Valid UpdateTaskRequestDto requestDto) {
        service.updateTask(id, requestDto);
    }
}
