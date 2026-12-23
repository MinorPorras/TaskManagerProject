package com.minor.taskmanagerproject.project.exception;

public class ProjectNameConflictException extends RuntimeException {
    public ProjectNameConflictException(String name) {
            super("There is already a project with name " + name);
    }
}
