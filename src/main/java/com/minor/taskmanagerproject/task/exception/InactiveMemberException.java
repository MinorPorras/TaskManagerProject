package com.minor.taskmanagerproject.task.exception;

public class InactiveMemberException extends RuntimeException {

    public InactiveMemberException() {
        super("The selected member is inactive");
    }

}
