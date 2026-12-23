package com.minor.taskmanagerproject.category.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.minor.taskmanagerproject.common.exception.ErrorResponse;

@RestControllerAdvice
public class CategoryExceptionHandler {

       @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ErrorResponse> manageCategoryNotFound(CategoryNotFoundException ex) {
        return buildError(HttpStatus.NOT_FOUND, ex);
    }

    @ExceptionHandler({
        CategoryAlreadyInactiveException.class, 
        CategoryAlreadyActiveException.class
    })
    public ResponseEntity<ErrorResponse> manageCategoryAlreadyInactive(CategoryAlreadyInactiveException ex) {
        return buildError(HttpStatus.BAD_REQUEST, ex);
    }

    @ExceptionHandler(CategoryNameConflictException.class)
    public ResponseEntity<ErrorResponse> manageCategoryNameConflict(CategoryNameConflictException ex) {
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
