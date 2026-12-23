package com.minor.taskmanagerproject.task.exception;

import java.util.UUID;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException() {
        super("Task not found");
    }

    public TaskNotFoundException(UUID id) {
        super("Task with ID: " + id + " not found");
    }

}
