package com.minor.taskmanagerproject.member.exception;

public class MemberAlreadyActiveException extends RuntimeException {
    public MemberAlreadyActiveException() {
        super("The member is already active");
    }
}
