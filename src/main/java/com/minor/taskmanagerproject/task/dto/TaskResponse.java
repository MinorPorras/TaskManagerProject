package com.minor.taskmanagerproject.task.dto;

import com.minor.taskmanagerproject.task.TaskStatus;

import java.time.Instant;
import java.util.UUID;

public record TaskResponse(
        UUID id,
        String title,
        String description,
        ProjectSummary project,
        CategorySummary category,
        MemberSummary member,
        TaskStatus status,
        Instant createdAt,
        Instant updatedAt

) {
}
