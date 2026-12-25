package com.minor.taskmanagerproject.task.dto;

import java.util.List;
import java.util.UUID;

import com.minor.taskmanagerproject.task.TaskStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Request object for batch updating task statuses")
public record TaskStatusBatchUpdateRequest(
    @Schema(description = "List of task IDs to be updated", example = "[\"550e8400-e29b-41d4-a716-446655440000\", \"550e8400-e29b-41d4-a716-446655440001\"]")
    @NotEmpty
    List<UUID> ids,
    @Schema(description = "New status to be applied to the specified tasks", example = "COMPLETED")
    @NotNull
    TaskStatus status
) {

}
