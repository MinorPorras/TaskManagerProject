package com.minor.taskmanagerproject.member.exception;

import java.util.UUID;

public class MemberNotFoundException extends RuntimeException {
    public MemberNotFoundException(UUID id) {
        super("The member with id: " + id + " was not found");
    }
}
