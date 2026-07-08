package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.CategoryDTO;
import com.martinmsq.store.models.Category;
import com.martinmsq.store.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Category", description = "Controller for managing categories")
@RestController
@RequestMapping("api")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    //ADMIN ENDPOINTS

    @Operation(summary = "Get category by ID", description = "Retrieve a category by its unique ID (admin).")
    @GetMapping("/admin/categories/id/{id}")
    public ResponseEntity<CategoryDTO> getCategoryByIdAdminController(
            @Parameter(description = "Category unique identifier") @PathVariable String id) {
        CategoryDTO category = categoryService.getCategoryByIdAdminService(UUID.fromString(id));
        return ResponseEntity.status(HttpStatus.OK).body(category);
    }

    @Operation(summary = "Get all categories", description = "Retrieve a list of all categories (admin).")
    @GetMapping("/admin/categories/all")
    public ResponseEntity<List<CategoryDTO>> getAllCategoriesAdminController() {
        List<CategoryDTO> categories = categoryService.getAllCategoriesAdminService();
        return ResponseEntity.status(HttpStatus.OK).body(categories);
    }

    @Operation(summary = "Create a category", description = "Create a new category (admin).")
    @PostMapping("/admin/categories/create")
    public ResponseEntity<CategoryDTO> createCategoryAdminController(@Valid @RequestBody Category category) {
        CategoryDTO createdCategory = categoryService.createCategoryAdminService(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCategory);
    }

    @Operation(summary = "Update a category", description = "Update an existing category (admin).")
    @PutMapping("/admin/categories/update/{id}")
    public ResponseEntity<String> updateCategoryAdminController(
            @Parameter(description = "Category unique identifier") @PathVariable String id,
            @Valid @RequestBody Category category) {
        categoryService.updateCategoryAdminService(UUID.fromString(id), category);
        return ResponseEntity.status(HttpStatus.OK).body("Category updated successfully");
    }

    @Operation(summary = "Delete a category", description = "Delete a category by its unique ID (admin).")
    @DeleteMapping("/admin/categories/delete/{id}")
    public ResponseEntity<String> deleteCategoryAdminController(
            @Parameter(description = "Category unique identifier") @PathVariable String id) {
        categoryService.deleteCategoryAdminService(UUID.fromString(id));
        return ResponseEntity.status(HttpStatus.OK).body("Category deleted successfully");
    }

}
