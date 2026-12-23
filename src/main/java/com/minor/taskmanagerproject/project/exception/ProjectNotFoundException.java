package com.minor.taskmanagerproject.project.exception;

import java.util.UUID;

public class ProjectNotFoundException extends RuntimeException {
    public ProjectNotFoundException(UUID id) {
        super("Project with id: " + id + " not found");
    }
}
