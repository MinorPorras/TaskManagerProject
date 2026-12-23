package com.minor.taskmanagerproject.project.exception;

import java.util.UUID;

public class ProjectAlreadyActiveException extends RuntimeException {
    public ProjectAlreadyActiveException(UUID id, String name) {
        super("Project with id: " + id + " and name: " + name + " is already active");
    }
}
