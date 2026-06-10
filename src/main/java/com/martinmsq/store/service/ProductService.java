package com.martinmsq.store.service;

import com.martinmsq.store.DTO.CategoryDTO;
import com.martinmsq.store.DTO.ProductDTO;
import com.martinmsq.store.exceptions.ResourceNotFoundException;
import com.martinmsq.store.models.Category;
import com.martinmsq.store.models.Product;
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

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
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
                product.getId(),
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

    public ProductDTO createProductAdminService(Product product) {
        product.setId(null);
        Product savedProduct = productRepository.save(product);
        return convertToDTO(savedProduct);
    }

    public void updateProductAdminService(UUID id, Product product) {
        if (product.getId() != null && !id.equals(product.getId())) {
            throw new IllegalArgumentException("The path ID does not match the product ID in the request body");
        }
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        existingProduct.setTitle(product.getTitle());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setDimensions(product.getDimensions());
        existingProduct.setStock(product.getStock());
        existingProduct.setThumbnailUrl(product.getThumbnailUrl());
        existingProduct.setFileUrl(product.getFileUrl());
        existingProduct.setFileSize(product.getFileSize());
        existingProduct.setFormat(product.getFormat());
        existingProduct.setCreatedAt(product.getCreatedAt());
        existingProduct.setEnabled(product.getEnabled());
        existingProduct.setCategories(product.getCategories());

        productRepository.save(existingProduct);
    }

    public void deleteProductAdminService(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        productRepository.delete(product);
    }
}
