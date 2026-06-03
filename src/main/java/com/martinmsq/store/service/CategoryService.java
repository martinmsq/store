package com.martinmsq.store.service;

import com.martinmsq.store.DTO.CategoryDTO;
import com.martinmsq.store.exceptions.AlreadyExistsRequestException;
import com.martinmsq.store.exceptions.ResourceNotFoundException;
import com.martinmsq.store.models.Category;
import com.martinmsq.store.repo.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    private CategoryDTO convertToDTO(Category category) {
        return new CategoryDTO(category.getId(), category.getName());
    }

    // ADMIN SERVICES

    public CategoryDTO getCategoryByIdAdminService(UUID id) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found."));
        return convertToDTO(category);
    }

    public List<CategoryDTO> getAllCategoriesAdminService() {
        return categoryRepository.findAll().stream().map(this::convertToDTO).toList();
    }

    public CategoryDTO createCategoryAdminService(Category category) {
        if (categoryRepository.existsByName(category.getName())) {
            throw new AlreadyExistsRequestException("Category with this name already exists.");
        }
        category.setId(null);
        Category newCategory = categoryRepository.save(category);
        return convertToDTO(newCategory);
    }

    public void updateCategoryAdminService(UUID id, Category category) {
        Category existingCategory = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found."));

        if (!existingCategory.getName().equals(category.getName()) && categoryRepository.existsByName(category.getName())) {
            throw new AlreadyExistsRequestException("Category with this name already exists.");
        }

        existingCategory.setName(category.getName());
        categoryRepository.save(existingCategory);
    }

    public void deleteCategoryAdminService(UUID id) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found."));
        categoryRepository.delete(category);
    }
}
