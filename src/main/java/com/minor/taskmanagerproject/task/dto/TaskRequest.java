package com.minor.taskmanagerproject.task.dto;

import com.minor.taskmanagerproject.task.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

@Schema(description = "Necessary data to create or update a task")
public record TaskRequest(
        @Schema(description = "Title of the task")
        @NotBlank
        @Size(min = 1, max = 50)
        String title,
        @Schema(description = "Description of the task")
        @Size(max = 300)
        String description,
        @Schema(description = "Project ID")
        @NotNull
        UUID projectId,
        @Schema(description = "Category ID")
        UUID categoryId,
        @Schema(description = "Member ID")
        UUID memberId,
        @Schema(description = "Status of the task")
        @NotNull
        TaskStatus status
) {
}
