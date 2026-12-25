package com.minor.taskmanagerproject.project;

import com.minor.taskmanagerproject.common.exception.ErrorResponse;
import com.minor.taskmanagerproject.project.dto.ProjectDetailsResponse;
import com.minor.taskmanagerproject.project.dto.ProjectRequest;
import com.minor.taskmanagerproject.project.dto.ProjectResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@Tag(name = "Projects", description = "API endpoints for managing projects")
@RestController
@RequestMapping("/projects")
public class ProjectController {
    private final ProjectService projectService;
    private final ProjectMapper projectMapper;

    public ProjectController(ProjectService projectService, ProjectMapper projectMapper) {
        this.projectService = projectService;
        this.projectMapper = projectMapper;
    }

    @Operation(
            operationId = "getProjectDetails",
            summary = "Get details of a project by its ID",
            description = "Retrieves the details of a project based on its unique identifier."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Project details retrieved successfully",
            content = @Content(schema = @Schema(implementation = ProjectResponse.class))
    )
    @ApiResponse(
            responseCode = "404",
            description = "Project not found",
            content = @Content
    )
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(
            @Parameter(
                    description = "Unique identifier of the project",
                    required = true,
                    example = "123e4567-e89b-12d3-a456-426614174000"
            )
            @PathVariable UUID id){
        return ResponseEntity.ok(projectMapper.toResponse(projectService.getById(id)));
    }

    @Operation(
        operationId = "getProjectCompleteDetails",
        summary = "Get project complete details",
        description = "Get the complete project information, including a summary list of all its tasks and their respective states"
    )
    @ApiResponse(
        responseCode = "200",
        description = "Complete project details retrieved successfully",
        content = @Content(schema = @Schema(implementation = ProjectDetailsResponse.class))
    )
   @ApiResponse(
            responseCode = "404",
            description = "Project not found",
            content = @Content
    )
    @GetMapping("/{id}/details")
    public ResponseEntity<ProjectDetailsResponse> getProjectCompleteDetails(
        @PathVariable UUID id
    ){
        return ResponseEntity.ok(projectService.getProjectDetails(id));
    }

    @Operation(
            operationId = "getAllProjects",
            summary = "Get all active projects",
            description = "Retrieves a list of all active projects."
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of active projects retrieved successfully",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ProjectResponse.class)))
    )
    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getAllProjects(){
        return ResponseEntity.ok(projectMapper.toResponse(projectService.getAll()));
    }

    @Operation(
            operationId = "searchProjectsByName",
            summary = "Search for active projects by name",
            description = "Retrieves a list of active projects based on the provided name."
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of active projects retrieved successfully for that specific name",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ProjectResponse.class)))
    )
    @GetMapping("/search")
    public ResponseEntity<List<ProjectResponse>> searchByName(
            @Parameter(description = "Name of the project to search for",
            required = true,
            example = "Project Name")
            @RequestParam String name
    ){
        return ResponseEntity.ok(projectMapper.toResponse(projectService.searchActiveByName(name)));
    }

    @Operation(
            operationId = "getTrashProjects",
            summary = "Retrieve all projects in the trash",
            description = "Retrieves a list of all projects that are currently in the trash."
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of projects in the trash retrieved successfully",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ProjectResponse.class)))
    )
    @GetMapping("/trash")
    public ResponseEntity<List<ProjectResponse>> getTrash(){
        return ResponseEntity.ok(projectMapper.toResponse(projectService.getAllTrash()));
    }

    @Operation(
            operationId = "searchTrashProjectsByName",
            summary = "Search for projects in the trash by name",
            description = "Retrieves a list of projects that are currently in the trash based on the provided name."
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of projects in the trash retrieved successfully for that specific name",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ProjectResponse.class)))
    )
    @GetMapping("/trash/search")
    public ResponseEntity<List<ProjectResponse>> searchTrashByName(
            @Parameter(
                description = "Name of the project to search for",
                required = true,
                example = "Project Name"
            )
            @RequestParam String name){
        return ResponseEntity.ok(projectMapper.toResponse(projectService.searchInactiveByName(name)));
    }

    @Operation(
            operationId = "createProject",
            summary = "Create a new project",
            description = "Creates a new project based on the provided details."
    )
    @ApiResponse(
            responseCode = "201",
            description = "Project created successfully",
            content = @Content(schema = @Schema(implementation = ProjectResponse.class))
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid request body",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @ApiResponse(
            responseCode = "409",
            description = "A project with the same name already exists",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @PostMapping
    public ResponseEntity<ProjectResponse> create(
            @Parameter(
                description = "Project details to create",
                required = true,
                content = @Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = @Schema(implementation = ProjectRequest.class)
                )
            )
            @RequestBody @Valid ProjectRequest dto){
        var projectResponse = projectMapper.toResponse(projectService.create(dto));
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(projectResponse.id())
                .toUri();
        return ResponseEntity.created(location).body(projectResponse);
    }

    @Operation(
            operationId = "updateProject",
            summary = "Update an existing project",
            description = "Updates an existing project with the provided data"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Project updated successfully",
            content = @Content(schema = @Schema(implementation = ProjectResponse.class))
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid request body",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @ApiResponse(
            responseCode = "404",
            description = "Project not found",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @ApiResponse(
            responseCode = "409",
            description = "A project with the same name already exists",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> update (
            @Parameter(
                description = "ID of the project to update",
                required = true,
                example = "00000000-0000-0000-0000-000000000000"
            )
            @PathVariable UUID id,
            @Parameter(
                    description = "Project details to update",
                    required = true,
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ProjectRequest.class)
                    )
            )
            @RequestBody @Valid ProjectRequest dto){
        var projectResponse = projectMapper.toResponse(projectService.update(dto, id));
        return ResponseEntity.ok(projectResponse);
    }

    @Operation(
            operationId = "deactivateProject",
            summary = "Deactivate an existing project",
            description = "Deactivates an existing project"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Project deactivated successfully"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Project not found",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivate(
            @Parameter(
                    description = "ID of the project to deactivate",
                    required = true,
                    example = "00000000-0000-0000-0000-000000000000"
            )
            @PathVariable UUID id){
        projectService.deactivate(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            operationId = "activateProject",
            summary = "Restore a project from the trash",
            description = "Restores the specified project from the trash"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Project restored successfully"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Project not found",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @PatchMapping("/trash/{id}/restore")
    public ResponseEntity<ProjectResponse> restore(
            @Parameter(
                    description = "ID of the project to restore",
                    required = true,
                    example = "00000000-0000-0000-0000-000000000000"
            )
            @PathVariable UUID id){
        Project restoredProject = projectService.restore(id);
        ProjectResponse response = projectMapper.toResponse(restoredProject);
        return ResponseEntity.ok(response);
    }

}
