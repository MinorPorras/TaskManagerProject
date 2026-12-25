package com.minor.taskmanagerproject.task;

import com.minor.taskmanagerproject.category.Category;
import com.minor.taskmanagerproject.category.CategoryRepository;
import com.minor.taskmanagerproject.category.exception.CategoryNotFoundException;
import com.minor.taskmanagerproject.member.Member;
import com.minor.taskmanagerproject.member.MemberRepository;
import com.minor.taskmanagerproject.member.exception.MemberNotFoundException;
import com.minor.taskmanagerproject.project.Project;
import com.minor.taskmanagerproject.project.ProjectRepository;
import com.minor.taskmanagerproject.project.dto.TaskSummaryResponse;
import com.minor.taskmanagerproject.project.exception.ProjectNotFoundException;
import com.minor.taskmanagerproject.task.dto.TaskFilter;
import com.minor.taskmanagerproject.task.dto.TaskRequest;
import com.minor.taskmanagerproject.task.exception.InactiveCategoryException;
import com.minor.taskmanagerproject.task.exception.InactiveMemberException;
import com.minor.taskmanagerproject.task.exception.InactiveProjectException;
import com.minor.taskmanagerproject.task.exception.TaskAlreadyActiveException;
import com.minor.taskmanagerproject.task.exception.TaskAlreadyInactiveException;
import com.minor.taskmanagerproject.task.exception.TaskNotFoundException;
import com.minor.taskmanagerproject.task.specification.TaskSpecifications;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class TaskService {
    private final TaskRepository repository;
    private final ProjectRepository projectRepository;
    private final MemberRepository memberRepository;
    private final CategoryRepository categoryRepository;
    private final TaskMapper mapper;

    public TaskService(TaskRepository taskRepository, TaskMapper taskMapper, ProjectRepository projectRepository,
            MemberRepository memberRepository, CategoryRepository categoryRepository) {
        this.repository = taskRepository;
        this.mapper = taskMapper;
        this.projectRepository = projectRepository;
        this.memberRepository = memberRepository;
        this.categoryRepository = categoryRepository;
    }

    // ------------------------------ CRUD Operations
    // -----------------------------------

    @Transactional
    public Task create(TaskRequest dto) {
        Project project = resolveProject(dto.projectId());
        Member member = resolveMember(dto.memberId());
        Category category = resolveCategory(dto.categoryId());

        Task task = mapper.toEntity(
                dto.title(),
                dto.description(),
                project,
                category,
                member,
                dto.status());

        return repository.save(task);
    }

    @Transactional
    public Task update(UUID id, TaskRequest dto) {
        Task task = repository.findByIdAndActiveTrue(id).orElseThrow(() -> new TaskNotFoundException(id));

        Project project = resolveProject(dto.projectId());
        Member member = resolveMember(dto.memberId());
        Category category = resolveCategory(dto.categoryId());

        task.setTitle(dto.title());
        task.setDescription(dto.description());
        task.setStatus(dto.status());
        task.setProject(project);
        task.setMember(member);
        task.setCategory(category);

        return task;
    }

    @Transactional
    public List<Task> updateStatus(List<UUID> ids, TaskStatus status) {
        List<Task> tasks = repository.findAllById(ids);
        if (tasks.size() != ids.size()) {
            throw new TaskNotFoundException();
        }
        tasks.forEach(task -> task.setStatus(status));
        return tasks;
    }

    @Transactional
    public void delete(UUID id) {
        // Validate existence of task and check if it's already inactive
        Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));

        if (!task.isActive()) {
            throw new TaskAlreadyInactiveException();
        }

        task.setActive(false);
    }

    @Transactional
    public Task restore(UUID id) {
        // Validate existence of task and check if it's already active
        var task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        if (task.isActive()) {
            throw new TaskAlreadyActiveException();
        }
        task.setActive(true);
        return task;
    }

    // ------------------------------ Read Operations
    // -----------------------------------

    // ------------------------------ Basic retrieval
    // ---------------------------------

    @Transactional(readOnly = true)
    public Task getActiveById(UUID id) {
        return repository.findByIdAndActiveTrue(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public Task getInactiveById(UUID id) {
        return repository.findByIdAndActiveFalse(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveWithoutMember() {
        return repository.findByMember_IdIsNullAndActiveTrue();
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveWithoutCategory() {
        return repository.findByCategory_IdIsNullAndActiveTrue();
    }

    // --------------------------------------------------------------------------------

    @Transactional(readOnly = true)
    public List<Task> getTop5ActiveOrderedByCreatedAtDesc() {
        return repository.findTop5ByActiveTrueOrderByCreatedAtDesc();
    }

    // ------------------------------------- Count and Exists
    // -------------------------------------------

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByActiveTrue();
    }

    @Transactional(readOnly = true)
    public long countActiveInProject(UUID projectId) {
        return repository.countByProject_IdAndActiveTrue(projectId);
    }

    @Transactional(readOnly = true)
    public long countActiveMemberTasksWithStatus(UUID memberId, TaskStatus status) {
        return repository.countByMember_IdAndStatusAndActiveTrue(memberId, status);
    }

    @Transactional(readOnly = true)
    public boolean existsActiveTasksInProject(UUID projectId) {
        return repository.existsByProject_IdAndActiveTrue(projectId);
    }

    @Transactional(readOnly = true)
    public boolean existsActiveMemberTasksWithStatus(UUID memberId, TaskStatus status) {
        return repository.existsByMember_IdAndStatusAndActiveTrue(memberId, status);
    }

    // -------------------------------- Pagination
    // -------------------------------------

    @Transactional(readOnly = true)
    public Page<Task> searchActive(TaskFilter filter, Pageable pageable) {
        return repository.findAll(
                TaskSpecifications.activeWithFilters(filter),
                pageable);
    }

    @Transactional(readOnly = true)
    public Page<Task> searchInactive(TaskFilter filter, Pageable pageable) {
        return repository.findAll(
                TaskSpecifications.inactiveWithFilters(filter),
                pageable);
    }

    @Transactional(readOnly = true)
    public List<TaskSummaryResponse> getTaskSummariesByProject(UUID id){
        return  repository.findActiveSummariesByProjectId(id);
    }

    // -------------------------------- Helper methods
    // -------------------------------------
    
    private Project resolveProject(UUID id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));

        if (!project.isActive()) {
            throw new InactiveProjectException();
        }

        return project;
    }

    private Member resolveMember(UUID id) {
        if (id == null) {
            return null;
        }

        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));

        if (!member.isActive()) {
            throw new InactiveMemberException();
        }

        return member;
    }

    private Category resolveCategory(UUID id) {
        if (id == null) {
            return null;
        }

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        if (!category.isActive()) {
            throw new InactiveCategoryException();
        }

        return category;
    }
}
