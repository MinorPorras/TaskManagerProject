package com.minor.taskmanagerproject.category;

public class CategoryAlreadyActiveException extends RuntimeException {
    public CategoryAlreadyActiveException() {
        super("Category is already active");
    }
}
