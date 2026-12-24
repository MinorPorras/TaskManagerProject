package com.minor.taskmanagerproject.task.dto;

import com.minor.taskmanagerproject.task.TaskStatus;

import jakarta.validation.constraints.NotNull;

public record TaskStatusRequest(@NotNull TaskStatus status) {

}
