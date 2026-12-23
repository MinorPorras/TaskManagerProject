package com.minor.taskmanagerproject.task.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.minor.taskmanagerproject.common.exception.ErrorResponse;

@RestControllerAdvice
public class TaskExceptionHandler {
    

    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            TaskNotFoundException ex
    ) {
        return buildError(HttpStatus.NOT_FOUND, ex);
    }

    @ExceptionHandler({
        TaskAlreadyActiveException.class, 
        TaskAlreadyInactiveException.class, 
        InvalidTaskStatusTransitionException.class, 
        InactiveProjectException.class, 
        InactiveCategoryException.class, 
        InactiveMemberException.class
    })
    public ResponseEntity<ErrorResponse> handleConflict(
            RuntimeException ex
    ) {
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
