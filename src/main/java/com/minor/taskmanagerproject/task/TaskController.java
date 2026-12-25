package com.minor.taskmanagerproject.task;

import java.net.URI;
import java.util.UUID;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.minor.taskmanagerproject.task.dto.TaskFilter;
import com.minor.taskmanagerproject.task.dto.TaskRequest;
import com.minor.taskmanagerproject.task.dto.TaskResponse;
import com.minor.taskmanagerproject.task.dto.TaskStatusBatchUpdateRequest;
import com.minor.taskmanagerproject.task.dto.TaskStatusBatchUpdateResponse;
import com.minor.taskmanagerproject.task.dto.TaskStatusRequest;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Tag(name = "Task Controller", description = "Controller for managing tasks")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    // ------------------------------ CRUD Operations
    // -----------------------------------
    @PostMapping
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody TaskRequest dto) {
        Task createdTask = taskService.create(dto);
        TaskResponse response = taskMapper.toResponse(createdTask);
        URI location = URI.create("/api/tasks/" + createdTask.getId());
        return ResponseEntity.created(location).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(@PathVariable UUID id, @Valid @RequestBody TaskRequest dto) {
        Task updatedTask = taskService.update(id, dto);
        TaskResponse response = taskMapper.toResponse(updatedTask);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/status")
    public ResponseEntity<TaskStatusBatchUpdateResponse> updateStatus(@Valid @RequestBody TaskStatusBatchUpdateRequest dto) {
        var updatedTasks = taskService.updateStatus(dto.ids(), dto.status());
        var response = taskMapper.toStatusResponseList(updatedTasks);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/restore")
    public ResponseEntity<TaskResponse> restore(@PathVariable UUID id) {
        Task restoredTask = taskService.restore(id);
        TaskResponse response = taskMapper.toResponse(restoredTask);
        return ResponseEntity.ok(response);
    }

    // ------------------------------ Read Operations
    // -----------------------------------

    // ------------------------------ Basic retrieval
    // ---------------------------------

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getActiveById(@PathVariable UUID id) {
        Task task = taskService.getActiveById(id);
        TaskResponse response = taskMapper.toResponse(task);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/trash/{id}")
    public ResponseEntity<TaskResponse> getTrashById(@PathVariable UUID id) {
        Task task = taskService.getInactiveById(id);
        TaskResponse response = taskMapper.toResponse(task);
        return ResponseEntity.ok(response);
    }

    // ------------------------------- Search queries
    // -----------------------------------------

    @GetMapping("/search")
    public ResponseEntity<Page<TaskResponse>> search(
            @Valid @ModelAttribute TaskFilter filter,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<TaskResponse> response = taskService
                .searchActive(filter, pageable)
                .map(taskMapper::toResponse);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/trash/search")
    public ResponseEntity<Page<TaskResponse>> searchTrash(
            @Valid @ModelAttribute TaskFilter filter,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<TaskResponse> response = taskService
                .searchInactive(filter, pageable)
                .map(taskMapper::toResponse);
        return ResponseEntity.ok(response);
    }

    // ------------------------------- Counters,
    // -----------------------------------------

    @GetMapping("/count-tasks")
    public ResponseEntity<Long> countActiveTasks() {
        long count = taskService.countActive();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/member/{memberId}/count-tasks")
    public ResponseEntity<Long> countActiveMemberTasksWithStatus(
            @PathVariable UUID memberId,
            @RequestParam TaskStatus status) {
        long count = taskService.countActiveMemberTasksWithStatus(memberId, status);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/project/{projectId}/count-tasks")
    public ResponseEntity<Long> countActiveTasksInProject(@PathVariable UUID projectId) {
        long count = taskService.countActiveInProject(projectId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("recent-tasks")
    public ResponseEntity<List<TaskResponse>> getTop5RecentTasks() {
        List<Task> tasks = taskService.getTop5ActiveOrderedByCreatedAtDesc();
        List<TaskResponse> responses = taskMapper.toResponseList(tasks);
        return ResponseEntity.ok(responses);
    }

}
