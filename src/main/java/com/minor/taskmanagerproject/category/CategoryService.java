package com.minor.taskmanagerproject.category;

import com.minor.taskmanagerproject.category.dto.CategoryRequest;
import com.minor.taskmanagerproject.category.exception.CategoryAlreadyActiveException;
import com.minor.taskmanagerproject.category.exception.CategoryAlreadyInactiveException;
import com.minor.taskmanagerproject.category.exception.CategoryNameConflictException;
import com.minor.taskmanagerproject.category.exception.CategoryNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;


    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper){
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Transactional
    public Category create(CategoryRequest dto){
        return categoryRepository.save(categoryMapper.toEntity(dto));
    }
    @Transactional
    public Category update(UUID id, CategoryRequest dto){
        Category category = getById(id);
        category.setName(dto.name());
        return category;
    }
    @Transactional
    public void deactivate(UUID id){
        Category category = getById(id);
        if(!category.isActive()){
            throw new CategoryAlreadyInactiveException();
        }
        category.setActive(false);
    }

    @Transactional
    public Category restore(UUID id){
        Category category = getById(id);
        if(category.isActive()){
            throw new CategoryAlreadyActiveException();
        }
        boolean anotherActiveCategoryHasSameName = categoryRepository.existsByNameAndActiveTrue(category.getName());
        if(anotherActiveCategoryHasSameName){
            throw new CategoryNameConflictException(category.getName());
        }
        category.setActive(true);
        return category;
    }

    @Transactional(readOnly = true)
    public List<Category> getAllActiveCategories(){
        return categoryRepository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public List<Category> getAllInactiveCategories(){
        return categoryRepository.findByActiveFalse();
    }

    @Transactional(readOnly = true)
    public List<Category> searchActiveByName(String name){
        return categoryRepository.findByNameContainingIgnoreCaseAndActiveTrue(name);
    }

    @Transactional(readOnly = true)
    public List<Category> searchInactiveByName(String name){
        return categoryRepository.findByNameContainingIgnoreCaseAndActiveFalse(name);
    }

    @Transactional(readOnly = true)
    public Category getById(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }
}
