package com.minor.taskmanagerproject.category;

public class CategoryAlreadyInactiveException extends RuntimeException {
    public CategoryAlreadyInactiveException() {
        super("Category is already inactive");
    }
}
