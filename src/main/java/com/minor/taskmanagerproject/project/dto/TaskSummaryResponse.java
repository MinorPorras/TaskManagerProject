package com.minor.taskmanagerproject.project.dto;

import java.util.UUID;

import com.minor.taskmanagerproject.task.TaskStatus;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Summary of the relevant information for tasks")
public record TaskSummaryResponse(
    @Schema(description = "Id of the task", example = "550e8400-e29b-41d4-a716-446655440001")
    UUID id,
    @Schema(description = "The title of the task", example = "Create method")
    String Title,
    @Schema(description = "The task state", example = "IN_PROGRESS")
    TaskStatus status
) {

}
