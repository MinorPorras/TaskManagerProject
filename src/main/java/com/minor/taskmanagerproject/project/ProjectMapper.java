package com.minor.taskmanagerproject.project;

import com.minor.taskmanagerproject.project.dto.ProjectRequest;
import com.minor.taskmanagerproject.project.dto.ProjectResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProjectMapper {
    public Project toEntity(ProjectRequest dto){
        return new Project(
                dto.name(),
                dto.description()
        );
    }

    public ProjectResponse toResponse(Project entity){
        return new ProjectResponse(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.isActive()
        );
    }

    public List<ProjectResponse> toResponse(List<Project> entities){
        return entities.stream()
                .map(this::toResponse)
                .toList();
    }
}
