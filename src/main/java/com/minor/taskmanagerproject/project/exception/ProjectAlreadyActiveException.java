package com.minor.taskmanagerproject.project.exception;

public class ProjectAlreadyActiveException extends RuntimeException {
  public ProjectAlreadyActiveException(String message) {
    super(message);
  }
}
