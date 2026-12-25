package com.minor.taskmanagerproject.project;

import com.minor.taskmanagerproject.member.MemberMapper;
import com.minor.taskmanagerproject.project.dto.ProjectDetailsResponse;
import com.minor.taskmanagerproject.project.dto.ProjectRequest;
import com.minor.taskmanagerproject.project.dto.TaskSummaryResponse;
import com.minor.taskmanagerproject.project.exception.ProjectAlreadyActiveException;
import com.minor.taskmanagerproject.project.exception.ProjectAlreadyInactiveException;
import com.minor.taskmanagerproject.project.exception.ProjectNameConflictException;
import com.minor.taskmanagerproject.project.exception.ProjectNotFoundException;
import com.minor.taskmanagerproject.task.TaskRepository;

import com.minor.taskmanagerproject.task.TaskService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ProjectService {

    private final MemberMapper memberMapper;
    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;

    private final TaskRepository taskRepository;

    public ProjectService(ProjectRepository projectRepository, ProjectMapper projectMapper,
            TaskRepository taskRepository, MemberMapper memberMapper) {
        this.projectRepository = projectRepository;
        this.projectMapper = projectMapper;
        this.taskRepository = taskRepository;
        this.memberMapper = memberMapper;
    }

    @Transactional(readOnly = true)
    public List<Project> getAll() {
        return projectRepository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public List<Project> getAllTrash() {
        return projectRepository.findByActiveFalse();
    }

    @Transactional(readOnly = true)
    public List<Project> searchActiveByName(String name) {
        return projectRepository.findByNameContainingIgnoreCaseAndActiveTrue(name);
    }

    @Transactional(readOnly = true)
    public Project getById(UUID id) {
        return projectRepository.findById(id).orElseThrow(() -> new ProjectNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public ProjectDetailsResponse getProjectDetails(UUID id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        List<TaskSummaryResponse> tasks = taskRepository.findActiveSummariesByProjectId(id);
        return new ProjectDetailsResponse(projectMapper.toResponse(project), tasks);
    }

    @Transactional(readOnly = true)
    public List<Project> searchInactiveByName(String name) {
        return projectRepository.findByNameContainingIgnoreCaseAndActiveFalse(name);
    }

    @Transactional
    public Project create(ProjectRequest dto) {
        Project project = projectMapper.toEntity(dto);
        boolean exists = projectRepository.existsByNameAndActiveTrue(project.getName());
        if (exists) {
            throw new ProjectNameConflictException(project.getName());
        }
        project.setActive(true);
        return projectRepository.save(project);
    }

    @Transactional
    public Project update(ProjectRequest dto, UUID id) {
        Project project = getById(id);
        boolean exists = projectRepository.existsByNameAndActiveTrueAndIdNot(project.getName(), id);
        if (exists) {
            throw new ProjectNameConflictException(project.getName());
        }
        project.setName(dto.name());
        project.setDescription(dto.description());
        project.setActive(true);
        return projectRepository.save(project);
    }

    @Transactional
    public void deactivate(UUID id) {
        Project project = getById(id);
        if (!project.isActive()) {
            throw new ProjectAlreadyInactiveException(id, project.getName());
        }

        project.setActive(false);
    }

    @Transactional
    public Project restore(UUID id) {
        Project project = getById(id);
        if (project.isActive()) {
            throw new ProjectAlreadyActiveException(id, project.getName());
        }
        boolean exists = projectRepository.existsByNameAndActiveTrue(project.getName());
        if (exists) {
            throw new ProjectNameConflictException(project.getName());
        }
        project.setActive(true);
        return project;
    }

}
