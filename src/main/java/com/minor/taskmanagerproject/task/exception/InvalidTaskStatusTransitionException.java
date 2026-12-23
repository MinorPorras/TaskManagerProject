package com.minor.taskmanagerproject.task.exception;

import com.minor.taskmanagerproject.task.TaskStatus;

public class InvalidTaskStatusTransitionException extends RuntimeException {

    public InvalidTaskStatusTransitionException(TaskStatus currentStatus, TaskStatus requested) {
        super("Invalid task status transition from " + currentStatus + " to " + requested);
    }

}
