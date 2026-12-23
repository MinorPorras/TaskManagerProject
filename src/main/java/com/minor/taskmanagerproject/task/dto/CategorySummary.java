package com.minor.taskmanagerproject.task.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "Display information about a category")
public record CategorySummary(
        @Schema(description = "The unique identifier of the category")
        UUID id,
        @Schema(description = "The title of the category")
        String title
) {
}
