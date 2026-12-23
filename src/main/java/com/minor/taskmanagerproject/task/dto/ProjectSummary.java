package com.minor.taskmanagerproject.project.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "Display information about a project")
public record ProjectSummary(
        @Schema(description = "The unique identifier of the project")
        UUID id,
        @Schema(description = "The title of the project")
        String title
) {
}
