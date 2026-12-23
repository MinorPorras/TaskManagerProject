package com.minor.taskmanagerproject.project.exception;

import java.util.UUID;

public class ProjectAlreadyInactiveException extends RuntimeException {
    public ProjectAlreadyInactiveException(UUID id, String name) {
        super("Project with id: " + id + " and name: " + name + " is already inactive");
    }
}
