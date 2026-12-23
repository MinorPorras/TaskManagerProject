package com.minor.taskmanagerproject.category;

import com.minor.taskmanagerproject.category.dto.CategoryRequest;
import com.minor.taskmanagerproject.category.dto.CategoryResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryMapper {
    public Category toEntity(CategoryRequest dto){
        return new Category(dto.name());
    }

    public CategoryResponse toResponse(Category entity){
        return new CategoryResponse(
                entity.getId(),
                entity.getName(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.isActive());
    }

    public List<CategoryResponse> toResponseList(List<Category> entities){
        return entities.stream()
                .map(this::toResponse)
                .toList();
    }
}

