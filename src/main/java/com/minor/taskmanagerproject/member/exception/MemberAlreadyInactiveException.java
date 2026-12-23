package com.minor.taskmanagerproject.member.exception;

public class MemberAlreadyInactiveException extends RuntimeException {
    public MemberAlreadyInactiveException() {
        super("The member is already inactive");
    }
}
