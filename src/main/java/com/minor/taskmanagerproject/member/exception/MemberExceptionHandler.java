package com.minor.taskmanagerproject.member.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.minor.taskmanagerproject.common.exception.ErrorResponse;

@RestControllerAdvice
public class MemberExceptionHandler {
    
    @ExceptionHandler(MemberNotFoundException.class)
    public ResponseEntity<ErrorResponse> manageMemberNotFound(MemberNotFoundException ex) {
        return buildError(HttpStatus.NOT_FOUND, ex);
    }

    @ExceptionHandler({MemberAlreadyActiveException.class, MemberAlreadyInactiveException.class})
    public ResponseEntity<ErrorResponse> manageMemberAlreadyActive(MemberAlreadyActiveException ex) {
        return buildError(HttpStatus.CONFLICT, ex);
    }

        private ResponseEntity<ErrorResponse> buildError(
        HttpStatus status,
        Exception ex
    ){
        ErrorResponse response = new ErrorResponse(
                status.value(),
                ex.getMessage(),
                List.of()
        );

        return ResponseEntity.status(status).body(response);
    }
}
