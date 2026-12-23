package com.minor.taskmanagerproject.category;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
    List<Category> findByNameContainingIgnoreCaseAndActiveTrue(String name);
    List<Category> findByNameContainingIgnoreCaseAndActiveFalse(String name);
    boolean existsByNameAndActiveTrue(String name);
    List<Category> findByActiveTrue();
    List<Category> findByActiveFalse();
}
