package com.minor.taskmanagerproject.category;

import com.minor.taskmanagerproject.category.dto.CategoryRequest;
import com.minor.taskmanagerproject.category.dto.CategoryResponse;
import com.minor.taskmanagerproject.common.exception.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@Tag(name = "Categories", description = "API endpoints for managing categories")
@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    public CategoryController(CategoryService categoryService, CategoryMapper categoryMapper) {
        this.categoryService = categoryService;
        this.categoryMapper = categoryMapper;
    }

    @Operation(
            operationId = "getCategoryById",
            summary = "Get category by id",
            description = "Returns a category with the specified id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Category found",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = CategoryResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid id",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Category not found",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getCategoryById(
            @PathVariable UUID id
    ) {
        Category category = categoryService.getById(id);

        return ResponseEntity.ok(categoryMapper.toResponse(category));
    }

    @Operation(
        operationId = "searchCategories",
        summary = "Search categories by name",
        description = "Retrieve categories by their name"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Coincidences founded",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))
    )
    @ApiResponse(
            responseCode = "400",
            description = "Name is required",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @GetMapping("/search")
    public ResponseEntity<List<CategoryResponse>> searchCategories(
            @Parameter(description = "Name of the category to search",required = true, in = ParameterIn.QUERY, example = "Work")
            @RequestParam("name") String name){
        List<Category> response = categoryService.searchActiveByName(name);
        return ResponseEntity.ok(categoryMapper.toResponseList(response));
    }

    @Operation(
            operationId = "getTrashCategories",
            summary = "Get all categories in trash",
            description = "Gets a complete list of categories in trash that had been deactivated."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Coincidences founded",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @GetMapping("/trash")
    public ResponseEntity<List<CategoryResponse>> getTrashCategories(){
        List<Category> response = categoryService.getAllInactiveCategories();
        return ResponseEntity.ok(categoryMapper.toResponseList(response));
    }

    @Operation(
            operationId = "searchTrashCategories",
            summary = "Search categories in trash",
            description = "Searches for categories in trash by name."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Coincidences founded",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))
    )
    @ApiResponse(
            responseCode = "400",
            description = "Name is required",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @GetMapping("/trash/search")
    public ResponseEntity<List<CategoryResponse>> searchTrashCategories(
            @Parameter(description = "Name of the category to search",required = true, in = ParameterIn.QUERY, example = "Work")
            @RequestParam("name") String name){
        List<Category> response = categoryService.searchInactiveByName(name);
        return ResponseEntity.ok(categoryMapper.toResponseList(response));
    }

    @Operation(
            operationId = "createCategory",
            summary = "Create a new category",
            description = "Creates a new category."
    )
    @ApiResponse(
            responseCode = "201",
            description = "Category created",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))
    )
    @ApiResponse(
            responseCode = "400",
            description = "Name is required",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Category with the same name already exists",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(@Valid @RequestBody CategoryRequest request){
        Category created = categoryService.create(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(categoryMapper.toResponse(created));
    }

    @Operation(
            operationId = "updateCategory",
            summary = "Update an existing category",
            description = "Updates an existing category name."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Category updated",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))
    )
    @ApiResponse(
            responseCode = "400",
            description = "Name is required",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Category not found",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Category with the same name already exists",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> updateCategory(@PathVariable UUID id, @Valid @RequestBody CategoryRequest request){
        Category response = categoryService.update(id, request);
        return ResponseEntity.ok(categoryMapper.toResponse(response));
    }

    @Operation(
            operationId = "deleteCategory",
            summary = "Delete an existing category",
            description = "Deletes an existing category by its ID."
    )
    @ApiResponse(
            responseCode = "204",
            description = "Category deleted"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid ID format",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Category not found",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable UUID id){
        categoryService.deactivate(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            operationId = "restoreCategory",
            summary = "Restore a deleted category",
            description = "Restores a deleted category by its ID."
    )
    @ApiResponse(
            responseCode = "204",
            description = "Category restored"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid ID format",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Category not found",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "The category is already deactivated",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @PatchMapping("/{id}/restore")
    public ResponseEntity<CategoryResponse> restoreCategory(@PathVariable("id") UUID id) {
        Category restoredCategory = categoryService.restore(id);
        CategoryResponse response = categoryMapper.toResponse(restoredCategory);
        return ResponseEntity.ok(response);
    }
}
