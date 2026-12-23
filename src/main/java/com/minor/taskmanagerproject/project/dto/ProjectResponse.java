package com.minor.taskmanagerproject.project.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(description = "Response for a project action")
public record ProjectResponse(
        @Schema(description = "Unique identifier of the project")
        UUID id,

        @Schema(description = "Name of the project")
        String name,

        @Schema(description = "Description of the project")
        String description,

        @Schema(description = "Creation date of the project")
        Instant createdAt,

        @Schema(description = "Last update date of the project")
        Instant updatedAt,

        @Schema(description = "Active status of the project")
        boolean active
) {
}
