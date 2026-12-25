package com.minor.taskmanagerproject.task;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.query.Param;

import com.minor.taskmanagerproject.project.dto.TaskSummaryResponse;

import java.util.UUID;
import java.util.List;
import java.util.Optional;
import java.time.Instant;

public interface TaskRepository extends JpaRepository<Task, UUID>, JpaSpecificationExecutor<Task> {
    Optional<Task> findByIdAndActiveTrue(UUID id);

    Optional<Task> findByIdAndActiveFalse(UUID id);

    boolean existsByIdAndActiveTrue(UUID id);

    List<Task> findByMember_IdIsNullAndActiveTrue();

    List<Task> findByCategory_IdIsNullAndActiveTrue();

    List<Task> findByProjectNameAndActiveTrue(String projectName);

    List<Task> findByCategoryNameAndActiveTrue(String categoryName);

    List<Task> findByMemberNameAndActiveTrue(String memberName);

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

    @Query("""
            select new com.minor.taskmanagerproject.task.dto.TaskSummaryResponse(
                t.id,
                t.title
            )
            from Task t
            where t.project.id = :projectId
              and t.active = true
            order by t.createdAt desc
            """)
    List<TaskSummaryResponse> findActiveSummariesByProjectId(
            @Param("projectId") UUID projectId);

}
