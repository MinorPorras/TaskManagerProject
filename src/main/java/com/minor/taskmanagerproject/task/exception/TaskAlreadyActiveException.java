package com.minor.taskmanagerproject.task.exception;

public class TaskAlreadyActiveException extends RuntimeException {

    public TaskAlreadyActiveException() {
        super("Task is already active");
    }

}
