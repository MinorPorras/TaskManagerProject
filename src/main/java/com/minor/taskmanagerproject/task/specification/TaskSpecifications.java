package com.minor.taskmanagerproject.task.specification;

import com.minor.taskmanagerproject.task.Task;
import com.minor.taskmanagerproject.task.dto.TaskFilter;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Locale;

public final class TaskSpecifications {

    private TaskSpecifications() {
    }

    public static Specification<Task> activeWithFilters(TaskFilter filter) {
        return withFilters(filter, true);
    }

    public static Specification<Task> inactiveWithFilters(TaskFilter filter) {
        return withFilters(filter, false);
    }

    public static Specification<Task> withFilters(
            TaskFilter filter,
            boolean active) {
        return (root, query, cb) -> {

            var predicates = new ArrayList<Predicate>();

            predicates.add(cb.equal(root.get("active"), active));

            if (filter.title() != null && !filter.title().isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("title")),
                                "%" + filter.title()
                                        .toLowerCase(Locale.ROOT) + "%"));
            }

            if (filter.projectName() != null && !filter.projectName().isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("project").get("name")),
                                "%" + filter.projectName()
                                        .toLowerCase(Locale.ROOT) + "%"));
            }

            if (filter.categoryName() != null && !filter.categoryName().isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("category").get("name")),
                                "%" + filter.categoryName()
                                        .toLowerCase(Locale.ROOT) + "%"));
            }

            if (filter.memberName() != null && !filter.memberName().isBlank()) {
                String pattern = "%" + filter.memberName()
                        .trim()
                        .toLowerCase(Locale.ROOT) + "%";

                predicates.add(
                        cb.or(
                                cb.like(
                                        cb.lower(root.get("member").get("name")),
                                        pattern),
                                cb.like(
                                        cb.lower(root.get("member").get("lastName")),
                                        pattern)));
            }

            if (filter.status() != null) {
                predicates.add(
                        cb.equal(root.get("status"), filter.status()));
            }

            if (filter.projectId() != null) {
                predicates.add(
                        cb.equal(
                                root.get("project").get("id"),
                                filter.projectId()));
            }

            if (filter.categoryId() != null) {
                predicates.add(
                        cb.equal(
                                root.get("category").get("id"),
                                filter.categoryId()));
            }

            if (filter.memberId() != null) {
                predicates.add(
                        cb.equal(
                                root.get("member").get("id"),
                                filter.memberId()));
            }

            // Creation date filters

            if (filter.createdAfter() != null) {
                predicates.add(
                        cb.greaterThan(
                                root.<Instant>get("createdAt"),
                                filter.createdAfter()));
            }

            if (filter.createdBefore() != null) {
                predicates.add(
                        cb.lessThan(
                                root.<Instant>get("createdAt"),
                                filter.createdBefore()));
            }

            // Update date filters

            if (filter.updatedAfter() != null) {
                predicates.add(
                        cb.greaterThan(
                                root.<Instant>get("updatedAt"),
                                filter.updatedAfter()));
            }

            if (filter.updatedBefore() != null) {
                predicates.add(
                        cb.lessThan(
                                root.<Instant>get("updatedAt"),
                                filter.updatedBefore()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}