package com.minor.taskmanagerproject.task.exception;

public class TaskAlreadyInactiveException extends RuntimeException {

    public TaskAlreadyInactiveException() {
        super("Task is already inactive");
    }

}
