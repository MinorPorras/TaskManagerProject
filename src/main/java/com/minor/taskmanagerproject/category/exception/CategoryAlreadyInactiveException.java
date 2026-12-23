package com.minor.taskmanagerproject.category.exception;

public class CategoryAlreadyInactiveException extends RuntimeException {
    public CategoryAlreadyInactiveException() {
        super("Category is already inactive");
    }
}
