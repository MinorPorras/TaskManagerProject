package com.minor.taskmanagerproject.task.exception;

public class InactiveProjectException extends RuntimeException {

    public InactiveProjectException() {
        super("The selected project is inactive");
    }

}
