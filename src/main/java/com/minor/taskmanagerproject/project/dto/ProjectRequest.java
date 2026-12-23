package com.minor.taskmanagerproject.project.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Necessary data to create or update a project")
public record ProjectRequest(
        @Schema(description = "Name of the project")
        @NotBlank(message = "Name is required")
        @Size(min = 1, max = 50, message = "Name must be between 1 and 50 characters")
        String name,

        @Schema(description = "Description of the project")
        @Size(max = 300, message = "Description must not exceed 300 characters")
        String description
) {
}
