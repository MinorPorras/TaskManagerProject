package com.minor.taskmanagerproject.project.exception;

public class ProjectAlreadyDeactivatedException extends RuntimeException {
  public ProjectAlreadyDeactivatedException(String message) {
    super(message);
  }
}
