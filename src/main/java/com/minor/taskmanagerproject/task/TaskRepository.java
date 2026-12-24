package com.minor.taskmanagerproject.task;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;
import java.util.List;
import java.util.Optional;
import java.time.Instant;

public interface TaskRepository extends JpaRepository<Task, UUID>, JpaSpecificationExecutor<Task> {
    // List<Task> findByActiveTrue();

    // List<Task> findByActiveFalse();

    // List<Task> findByTitleContainingIgnoreCase(String title);

    // List<Task> findByStatus(TaskStatus status);

    Optional<Task> findByIdAndActiveTrue(UUID id);

    Optional<Task> findByIdAndActiveFalse(UUID id);

    boolean existsByIdAndActiveTrue(UUID id);

    // List<Task> findByTitleContainingIgnoreCaseAndActiveTrue(String title);

    // List<Task> findByStatusAndActiveTrue(TaskStatus status);

    // List<Task> findByProject_IdAndActiveTrue(UUID projectId);

    // List<Task> findByMember_IdAndActiveTrue(UUID memberId);

    // List<Task> findByProject_IdAndStatusAndActiveTrue(UUID projectId, TaskStatus status);

    // List<Task> findByProject_IdAndMember_IdAndActiveTrue(UUID projectId, UUID memberId);

    // List<Task> findByProject_IdAndMember_IdAndStatusAndActiveTrue(UUID projectId, UUID memberId, TaskStatus status);

    List<Task> findByMember_IdIsNullAndActiveTrue();

    List<Task> findByCategory_IdIsNullAndActiveTrue();

    List<Task> findByProjectNameAndActiveTrue(String projectName);

    List<Task> findByCategoryNameAndActiveTrue(String categoryName);

    List<Task> findByMemberNameAndActiveTrue(String memberName);

    // List<Task> findByStatusInAndActiveTrue(List<TaskStatus> statuses);

    List<Task> findByActiveTrueOrderByCreatedAtDesc();

    List<Task> findTop5ByActiveTrueOrderByCreatedAtDesc();

    List<Task> findByCreatedAtBetweenAndActiveTrueOrderByCreatedAtDesc(
            Instant start,
            Instant end);

    List<Task> findByUpdatedAtAfterAndActiveTrueOrderByUpdatedAtDesc(Instant updatedAt);

    List<Task> findByProject_IdAndActiveTrueOrderByTitleAsc(UUID projectId);

    long countByActiveTrue();

    long countByProject_IdAndActiveTrue(UUID projectId);

    long countByMember_IdAndStatusAndActiveTrue(UUID memberId, TaskStatus status);

    boolean existsByProject_IdAndActiveTrue(UUID projectId);

    boolean existsByMember_IdAndStatusAndActiveTrue(UUID memberId, TaskStatus status);

    // Page<Task> findByActiveTrue(Pageable pageable);

    // Page<Task> findByProject_IdAndActiveTrue(UUID projectId, Pageable pageable);

    // Slice<Task> findByStatusAndActiveTrue(TaskStatus status, Pageable pageable);
}
