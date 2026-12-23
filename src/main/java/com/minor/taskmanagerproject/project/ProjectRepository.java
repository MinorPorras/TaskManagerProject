package com.minor.taskmanagerproject.project;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProjectRepository extends JpaRepository<Project, UUID> {
    List<Project> findByNameContainingIgnoreCaseAndActiveTrue(String name);
    List<Project> findByNameContainingIgnoreCaseAndActiveFalse(String name);
    boolean existsByNameAndActiveTrue(String name);
    List<Project> findByActiveTrue();
    List<Project> findByActiveFalse();
    boolean existsByNameAndActiveTrueAndIdNot(
            String name,
            UUID id
    );
}
