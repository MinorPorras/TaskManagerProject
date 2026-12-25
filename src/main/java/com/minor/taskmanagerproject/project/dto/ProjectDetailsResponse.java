package com.minor.taskmanagerproject.project.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Complete project details including its tasks")
public record ProjectDetailsResponse(
    @Schema(description = "The general details of the project")
    ProjectResponse project,
    @Schema(description = "A list of the general data of the tasks")
    List<TaskSummaryResponse> tasks
) {

}
