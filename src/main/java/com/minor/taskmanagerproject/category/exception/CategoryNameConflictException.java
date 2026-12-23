package com.minor.taskmanagerproject.category.exception;

public class CategoryNameConflictException extends RuntimeException {
    public CategoryNameConflictException(String name) {
        super("An active category with name: " + name + " already exists");
    }
}
