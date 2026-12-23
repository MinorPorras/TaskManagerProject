package com.minor.taskmanagerproject.category.exception;

public class CategoryAlreadyActiveException extends RuntimeException {
    public CategoryAlreadyActiveException() {
        super("Category is already active");
    }
}
