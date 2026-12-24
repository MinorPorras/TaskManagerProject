package com.minor.taskmanagerproject.task.dto;

import java.time.Instant;
import java.util.UUID;

import com.minor.taskmanagerproject.task.TaskStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;

@Schema(description = "Filter criteria for searching tasks")
public record TaskFilter(
        @Schema(description = "Title of the task to search for", example = "Implement login feature")
         String title,
        @Schema(description = "Status of the task to filter by", example = "IN_PROGRESS")
         TaskStatus status,
        @Schema(description = "ID of the project to filter tasks by", example = "550e8400-e29b-41d4-a716-446655440000")
         UUID projectId,
        @Schema(description = "Name of the project to filter tasks by", example = "Project Alpha")
         String projectName,
        @Schema(description = "ID of the category to filter tasks by", example = "550e8400-e29b-41d4-a716-446655440001")
         UUID categoryId,
        @Schema(description = "Name of the category to filter tasks by", example = "Backend Development")
         String categoryName,
        @Schema(description = "ID of the member to filter tasks by", example = "550e8400-e29b-41d4-a716-446655440002")
         UUID memberId,
        @Schema(description = "Name of the member to filter tasks by", example = "John Doe")
         String memberName,
        @Schema(description = "Filter tasks created after this timestamp", example = "2024-01-01T00:00:00Z")
         Instant createdAfter,
        @Schema(description = "Filter tasks created before this timestamp", example = "2024-12-31T23:59:59Z")
         Instant createdBefore,
        @Schema(description = "Filter tasks updated after this timestamp", example = "2024-01-01T00:00:00Z")
         Instant updatedAfter,
        @Schema(description = "Filter tasks updated before this timestamp", example = "2024-12-31T23:59:59Z")
         Instant updatedBefore
        ) {

    @AssertTrue(message = "Creation date range is invalid")
    public boolean isCreationRangeValid() {
        return createdAfter == null
                || createdBefore == null
                || createdAfter.isBefore(createdBefore);
    }

    @AssertTrue(message = "Update date range is invalid")
    public boolean isUpdateRangeValid() {
        return updatedAfter == null
                || updatedBefore == null
                || updatedAfter.isBefore(updatedBefore);
    }
}
