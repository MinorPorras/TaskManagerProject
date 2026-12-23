package com.minor.taskmanagerproject.member.exception;

public class MemberAlreadyInactiveException extends RuntimeException {
  public MemberAlreadyInactiveException(String message) {
    super(message);
  }
}
