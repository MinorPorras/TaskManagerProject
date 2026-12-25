package com.minor.taskmanagerproject.task;

import java.util.List;

import com.minor.taskmanagerproject.category.Category;
import com.minor.taskmanagerproject.member.Member;
import com.minor.taskmanagerproject.project.Project;
import com.minor.taskmanagerproject.task.dto.CategorySummary;
import com.minor.taskmanagerproject.task.dto.MemberSummary;
import com.minor.taskmanagerproject.task.dto.ProjectSummary;
import com.minor.taskmanagerproject.task.dto.TaskResponse;
import com.minor.taskmanagerproject.task.dto.TaskStatusBatchUpdateResponse;

public class TaskMapper {

    public ProjectSummary toProjectSummary(Project project) {
        return new ProjectSummary(
                project.getId(),
                project.getName());
    }

    public CategorySummary toCategorySummary(Category category) {
        return new CategorySummary(
                category.getId(),
                category.getName());
    }

    public MemberSummary toMemberSummary(Member member) {
        return new MemberSummary(
                member.getId(),
                member.getName().concat(" " + member.getLastName()),
                member.getSpeciality(),
                member.getPhoneNumber());
    }

    public Task toEntity(String title, String description, Project project, Category category, Member member,
            TaskStatus status) {
        return new Task(
                title,
                description,
                project,
                category,
                member,
                status);
    }

    public TaskResponse toResponse(Task entity) {
        ProjectSummary projectDto = toProjectSummary(entity.getProject());
        CategorySummary categoryDto = toCategorySummary(entity.getCategory());
        MemberSummary memberDto = toMemberSummary(entity.getMember());

        return new TaskResponse(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                projectDto,
                categoryDto,
                memberDto,
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt());
    }

    public List<TaskResponse> toResponseList(List<Task> entities) {
        return entities.stream()
                .map(this::toResponse)
                .toList();
    }

    public TaskStatusBatchUpdateResponse toStatusResponseList(List<Task> entities) {
        return new TaskStatusBatchUpdateResponse(
                entities.stream()
                        .map(this::toResponse)
                        .toList(),
                entities.size());
    }

}
