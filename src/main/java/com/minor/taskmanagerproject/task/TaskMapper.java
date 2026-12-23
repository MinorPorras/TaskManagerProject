package com.minor.taskmanagerproject.task;

import com.minor.taskmanagerproject.category.Category;
import com.minor.taskmanagerproject.member.Member;
import com.minor.taskmanagerproject.project.Project;
import com.minor.taskmanagerproject.task.dto.CategorySummary;
import com.minor.taskmanagerproject.task.dto.MemberSummary;
import com.minor.taskmanagerproject.task.dto.ProjectSummary;
import com.minor.taskmanagerproject.task.dto.TaskResponse;

public class TaskMapper {

    public Task toEntity(String title, String description, Project project, Category category, Member member, TaskStatus status){
        return new Task(
                title,
                description,
                project,
                category,
                member,
                status
        );
    }

    public TaskResponse toResponse(Task entity, ProjectSummary projectDto, CategorySummary categoryDto, MemberSummary memberDto){
        return new TaskResponse(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                projectDto,
                categoryDto,
                memberDto,
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

}
