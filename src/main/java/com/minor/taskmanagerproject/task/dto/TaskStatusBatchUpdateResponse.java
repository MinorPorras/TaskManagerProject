package com.minor.taskmanagerproject.task.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response DTO for updating various tasks states")
public record TaskStatusBatchUpdateResponse(
    @Schema(description = "List of all the updated tasks")
    List<TaskResponse> updatedTasks,
    @Schema(description = "Total count of correctly updated tasks")
    long totalUpdatedTasks
) {

}
