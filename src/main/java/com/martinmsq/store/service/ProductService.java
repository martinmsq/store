package com.martinmsq.store.service;

import com.martinmsq.store.DTO.CategoryDTO;
import com.martinmsq.store.DTO.ProductDTO;
import com.martinmsq.store.exceptions.ResourceNotFoundException;
import com.martinmsq.store.models.Category;
import com.martinmsq.store.models.Product;
import com.martinmsq.store.repo.CategoryRepository;
import com.martinmsq.store.repo.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    private CategoryDTO convertToCategoryDTO(Category category) {
        return new CategoryDTO(category.getId(), category.getName());
    }

    private ProductDTO convertToDTO(Product product) {
        List<CategoryDTO> categoryDTOs = null;
        if (product.getCategories() != null) {
            categoryDTOs = product.getCategories().stream()
                    .map(this::convertToCategoryDTO)
                    .collect(Collectors.toList());
        }
        return new ProductDTO(
                product.getTitle(),
                product.getDescription(),
                product.getPrice(),
                product.getDimensions(),
                product.getStock(),
                product.getThumbnailUrl(),
                product.getFileUrl(),
                product.getFileSize(),
                product.getFormat(),
                product.getCreatedAt(),
                product.getEnabled(),
                categoryDTOs
        );
    }

    private Category convertToCategory(CategoryDTO categoryDTO) {
        Category category = new Category();
        category.setId(categoryDTO.getId());
        return category;
    }

    private Product convertToProduct(ProductDTO productDTO, Product product) {
        product.setTitle(productDTO.getTitle());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setDimensions(productDTO.getDimensions());
        product.setStock(productDTO.getStock());
        product.setThumbnailUrl(productDTO.getThumbnailUrl());
        product.setFileUrl(productDTO.getFileUrl());
        product.setFileSize(productDTO.getFileSize());
        product.setFormat(productDTO.getFormat());
        product.setCreatedAt(productDTO.getCreatedAt());
        product.setEnabled(productDTO.getEnabled());
        if (productDTO.getCategories() != null && !productDTO.getCategories().isEmpty()) {
            boolean allCategoriesExist = productDTO.getCategories().stream()
                    .allMatch(cat -> categoryRepository.existsById(cat.getId()));
            if (allCategoriesExist) {
                List<Category> categories = productDTO.getCategories().stream()
                        .map(this::convertToCategory).collect(Collectors.toList());
                product.setCategories(categories);
            } else {
                throw new ResourceNotFoundException("One or more categories not found");
            }
        }else {
            throw new ResourceNotFoundException("One or more categories not found");
        }

        return product;
    }

    //USER SERVICES

    public ProductDTO getProductByIdService(UUID id) {
        Product product = productRepository.findByIdAndEnabledTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found or not enabled"));
        return convertToDTO(product);
    }

    public List<ProductDTO> getProductByTitleService(String title) {
        return productRepository.findByTitleAndEnabledTrue(title)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public Page<ProductDTO> getAllProductsEnabledService(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productsPage = productRepository.findByEnabled(true, pageable);
        return productsPage.map(this::convertToDTO);
    }

    public Page<ProductDTO> getProductsByCategoryIdService(UUID categoryId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productsPage = productRepository.findByCategories_IdAndEnabledTrue(categoryId, pageable);
        return productsPage.map(this::convertToDTO);
    }

    public Page<ProductDTO> getProductsByPriceLessThanOrEqualService(BigDecimal price, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productsPage = productRepository.findByPriceLessThanEqualAndEnabledTrue(price, pageable);
        return productsPage.map(this::convertToDTO);
    }

    public Page<ProductDTO> getProductsByPriceAndCategoryService(BigDecimal price, UUID categoryId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productsPage = productRepository.findByPriceLessThanEqualAndCategories_IdAndEnabledTrue(price, categoryId, pageable);
        return productsPage.map(this::convertToDTO);
    }

    // ADMIN SERVICES

    public Page<ProductDTO> getAllProductsAdminService(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productsPage = productRepository.findAll(pageable);
        return productsPage.map(this::convertToDTO);
    }

    public Page<ProductDTO> getProductsByEnabledAdminService(Boolean enabled, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productsPage = productRepository.findByEnabled(enabled, pageable);
        return productsPage.map(this::convertToDTO);
    }

    public ProductDTO createProductAdminService(ProductDTO productDTO) {
        Product newProduct = convertToProduct(productDTO, new Product());
        productRepository.save(newProduct);
        return productDTO;
    }

    public void updateProductAdminService(UUID id, ProductDTO productDTO) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Product newProduct = convertToProduct(productDTO, existingProduct);
        productRepository.save(newProduct);
    }

    public void deleteProductAdminService(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        productRepository.delete(product);
    }
}
