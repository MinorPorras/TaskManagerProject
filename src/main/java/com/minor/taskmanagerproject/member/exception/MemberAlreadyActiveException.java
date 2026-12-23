package com.minor.taskmanagerproject.member.exception;

public class MemberAlreadyActiveException extends RuntimeException {
  public MemberAlreadyActiveException(String message) {
    super(message);
  }
}
