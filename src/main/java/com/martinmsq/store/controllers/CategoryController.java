package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.CategoryDTO;
import com.martinmsq.store.models.Category;
import com.martinmsq.store.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    //ADMIN ENDPOINTS

    @GetMapping("/admin/categories/id/{id}")
    public ResponseEntity<CategoryDTO> getCategoryByIdAdminController(@PathVariable String id) {
        CategoryDTO category = categoryService.getCategoryByIdAdminService(UUID.fromString(id));
        return ResponseEntity.status(HttpStatus.OK).body(category);
    }

    @GetMapping("/admin/categories/all")
    public ResponseEntity<List<CategoryDTO>> getAllCategoriesAdminController() {
        List<CategoryDTO> categories = categoryService.getAllCategoriesAdminService();
        return ResponseEntity.status(HttpStatus.OK).body(categories);
    }

    @PostMapping("/admin/categories/create")
    public ResponseEntity<CategoryDTO> createCategoryAdminController(@Valid @RequestBody Category category) {
        CategoryDTO createdCategory = categoryService.createCategoryAdminService(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCategory);
    }

    @PutMapping("/admin/categories/update/{id}")
    public ResponseEntity<String> updateCategoryAdminController(@PathVariable String id, @Valid @RequestBody Category category) {
        categoryService.updateCategoryAdminService(UUID.fromString(id), category);
        return ResponseEntity.status(HttpStatus.OK).body("Category updated successfully");
    }

    @DeleteMapping("/admin/categories/delete/{id}")
    public ResponseEntity<String> deleteCategoryAdminController(@PathVariable String id) {
        categoryService.deleteCategoryAdminService(UUID.fromString(id));
        return ResponseEntity.status(HttpStatus.OK).body("Category deleted successfully");
    }

}
