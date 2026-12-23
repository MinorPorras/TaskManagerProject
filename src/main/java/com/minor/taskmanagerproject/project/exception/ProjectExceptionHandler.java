package com.minor.taskmanagerproject.project.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.minor.taskmanagerproject.common.exception.ErrorResponse;

@RestControllerAdvice
public class ProjectExceptionHandler {


    @ExceptionHandler(ProjectNotFoundException.class)
    public ResponseEntity<ErrorResponse> manageProjectNotFound(ProjectNotFoundException ex) {
        return buildError(HttpStatus.NOT_FOUND, ex);
    }

    @ExceptionHandler(ProjectNameConflictException.class)
    public ResponseEntity<ErrorResponse> manageProjectNameConflict(ProjectNameConflictException ex){
        return buildError(HttpStatus.CONFLICT, ex);

    }

    @ExceptionHandler({
        ProjectAlreadyActiveException.class, 
        ProjectAlreadyInactiveException.class
    })
    public ResponseEntity<ErrorResponse> manageProjectAlreadyActive(ProjectAlreadyActiveException ex){
        return buildError(HttpStatus.BAD_REQUEST, ex);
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
