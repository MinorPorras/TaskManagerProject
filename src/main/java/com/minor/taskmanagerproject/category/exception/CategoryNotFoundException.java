package com.minor.taskmanagerproject.category;

import java.util.UUID;

public class CategoryNotFoundException extends RuntimeException{
    public CategoryNotFoundException(UUID id){
        super("Category with id: " + id + " not found");
    }
}
