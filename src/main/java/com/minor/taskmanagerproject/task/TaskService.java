package com.minor.taskmanagerproject.task;

import com.minor.taskmanagerproject.category.Category;
import com.minor.taskmanagerproject.category.CategoryRepository;
import com.minor.taskmanagerproject.category.exception.CategoryNotFoundException;
import com.minor.taskmanagerproject.member.Member;
import com.minor.taskmanagerproject.member.MemberRepository;
import com.minor.taskmanagerproject.member.exception.MemberNotFoundException;
import com.minor.taskmanagerproject.project.Project;
import com.minor.taskmanagerproject.project.ProjectRepository;
import com.minor.taskmanagerproject.project.exception.ProjectNotFoundException;
import com.minor.taskmanagerproject.task.dto.TaskRequest;
import com.minor.taskmanagerproject.task.exception.InactiveCategoryException;
import com.minor.taskmanagerproject.task.exception.InactiveMemberException;
import com.minor.taskmanagerproject.task.exception.InactiveProjectException;
import com.minor.taskmanagerproject.task.exception.TaskAlreadyActiveException;
import com.minor.taskmanagerproject.task.exception.TaskAlreadyInactiveException;
import com.minor.taskmanagerproject.task.exception.TaskNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.time.Instant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;

@Service
public class TaskService {
    private final TaskRepository repository;
    private final ProjectRepository projectRepository;
    private final MemberRepository memberRepository;
    private final CategoryRepository categoryRepository;
    private final TaskMapper mapper;

    public TaskService(TaskRepository taskRepository, TaskMapper taskMapper, ProjectRepository projectRepository, MemberRepository memberRepository, CategoryRepository categoryRepository) {
        this.repository = taskRepository;
        this.mapper = taskMapper;
        this.projectRepository = projectRepository;
        this.memberRepository = memberRepository;
        this.categoryRepository = categoryRepository;
    }



    // ------------------------------ CRUD Operations -----------------------------------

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
                dto.status()
        );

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
    public void delete(UUID id) {
        // Validate existence of task and check if it's already inactive
        Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));

        if (!task.isActive()) {
            throw new TaskAlreadyInactiveException();
        }

        task.setActive(false);
    }

    @Transactional
    public void restore(UUID id){
        // Validate existence of task and check if it's already active
        var task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        if(task.isActive()){
            throw new TaskAlreadyActiveException();
        }
        task.setActive(true);
    }

    // ------------------------------ Read Operations -----------------------------------

    // ------------------------------ Basic retrieval ---------------------------------

    @Transactional(readOnly = true)
    public List<Task> getActive(){
        return repository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public List<Task> getInactive(){
        return repository.findByActiveFalse();
    }

    @Transactional(readOnly = true)
    public List<Task> getByTitle(String title){
        return repository.findByTitleContainingIgnoreCase(title);
    }

    @Transactional(readOnly = true)
    public List<Task> getByStatus(TaskStatus status){
        return repository.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public Task getActiveById(UUID id) {
        return repository.findByIdAndActiveTrue(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public boolean existsActiveById(UUID id){
        return repository.existsByIdAndActiveTrue(id);
    }

    // --------------------------------------------------------------------------------

    @Transactional(readOnly = true)
    public List<Task> getActiveByTitle(String title){
        return repository.findByTitleContainingIgnoreCaseAndActiveTrue(title);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveByStatus(TaskStatus status){
        return repository.findByStatusAndActiveTrue(status);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveByProjectId(UUID projectId){
        return repository.findByProject_IdAndActiveTrue(projectId);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveByMemberId(UUID memberId){
        return repository.findByMember_IdAndActiveTrue(memberId);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveByProjectIdAndStatus(UUID projectId, TaskStatus status){
        return repository.findByProject_IdAndStatusAndActiveTrue(projectId, status);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveByProjectIdAndMemberId(UUID projectId, UUID memberId){
        return repository.findByProject_IdAndMember_IdAndActiveTrue(projectId, memberId);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveByProjectIdAndMemberIdAndStatus(UUID projectId, UUID memberId, TaskStatus status){
        return repository.findByProject_IdAndMember_IdAndStatusAndActiveTrue(projectId, memberId, status);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveWithoutMember(){
        return repository.findByMember_IdIsNullAndActiveTrue();
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveWithoutCategory(){
        return repository.findByCategory_IdIsNullAndActiveTrue();
    }

    // --------------------------------------------------------------------------------

    @Transactional(readOnly = true)
    public List<Task> getActiveByProjectName(String projectName){
        return repository.findByProjectNameAndActiveTrue(projectName);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveByCategoryName(String categoryName){
        return repository.findByCategoryNameAndActiveTrue(categoryName);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveByMemberName(String memberName){
        return repository.findByMemberNameAndActiveTrue(memberName);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveByStatuses(List<TaskStatus> statuses){
        return repository.findByStatusInAndActiveTrue(statuses);
    }

    // ------------------------------------- Ordered results -------------------------------------------

    @Transactional(readOnly = true)
    public List<Task> getActiveOrderedByCreatedAtDesc(){
        return repository.findByActiveTrueOrderByCreatedAtDesc();
    }

    @Transactional(readOnly = true)
    public List<Task> getTop5ActiveOrderedByCreatedAtDesc(){
        return repository.findTop5ByActiveTrueOrderByCreatedAtDesc();
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveCreatedBetween(
        Instant start,
        Instant end
    ){
        return repository.findByCreatedAtBetweenAndActiveTrueOrderByCreatedAtDesc(start, end);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveUpdatedAfter(Instant updatedAt){
        return repository.findByUpdatedAtAfterAndActiveTrueOrderByUpdatedAtDesc(updatedAt);
    }

    @Transactional(readOnly = true)
    public List<Task> getActiveByProjectIdOrderedByTitleAsc(UUID projectId){
        return repository.findByProject_IdAndActiveTrueOrderByTitleAsc(projectId);
    }

    // ------------------------------------- Count and Exists -------------------------------------------

    @Transactional(readOnly = true)
    public long countActive(){
        return repository.countByActiveTrue();
    }

    @Transactional(readOnly = true)
    public long countActiveInProject(UUID projectId){
        return repository.countByProject_IdAndActiveTrue(projectId);
    }

    @Transactional(readOnly = true)
    public long countActiveMemberTasksWithStatus(UUID memberId, TaskStatus status){
        return repository.countByMember_IdAndStatusAndActiveTrue(memberId, status);
    }

    @Transactional(readOnly = true)
    public boolean existsActiveTasksInProject(UUID projectId){
        return repository.existsByProject_IdAndActiveTrue(projectId);
    }

    @Transactional(readOnly = true)
    public boolean existsActiveMemberTasksWithStatus(UUID memberId, TaskStatus status){
        return repository.existsByMember_IdAndStatusAndActiveTrue(memberId, status);
    }

    // -------------------------------- Pagination -------------------------------------

    @Transactional(readOnly = true)
    public Page<Task> getActivePaginated(Pageable pageable){
        return repository.findByActiveTrue(pageable);
    }

    @Transactional(readOnly = true)
    public Page<Task> getActiveInProjectPaginated(UUID projectId, Pageable pageable){
        return repository.findByProject_IdAndActiveTrue(projectId, pageable);
    }

    @Transactional(readOnly = true)
    public Slice<Task> getActiveByStatusPaginated(TaskStatus status, Pageable pageable){
        return repository.findByStatusAndActiveTrue(status, pageable);
    }


    // -------------------------------- Helper methods -------------------------------------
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
