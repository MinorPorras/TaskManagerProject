package com.minor.taskmanagerproject.category.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(description = "Category response data")
public record CategoryResponse(
        @Schema(description = "Category ID", example = "123e4567-e89b-12d3-a456-426614174000")
        UUID id,
        @Schema(description = "Category name", example = "Work", type = "string", maxLength = 20)
        String name,
        @Schema(description = "Category creation date", example = "2023-07-01T12:00:00Z")
        Instant createdAt,
        @Schema(description = "Category update date", example = "2023-07-01T12:00:00Z")
        Instant updatedAt,
        @Schema(description = "Category active status", example = "true")
        boolean active
) {
}
