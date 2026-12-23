package com.minor.taskmanagerproject.category.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Necessary data to create or update a category")
public record CategoryRequest(
        @Schema(description = "Category name", example = "Work", type = "string", maxLength = 20)
        @NotBlank(message = "Category name cannot be blank")
        @Size(min = 3, max = 20, message = "Category name must be between 3 and 20 characters")
        String name
) {
}
