package com.minor.taskmanagerproject.task.exception;

public class InactiveCategoryException extends RuntimeException {

    public InactiveCategoryException() {
        super("The selected category is inactive");
    }

}
