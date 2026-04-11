package com.martinmsq.store.service;

import com.martinmsq.store.DTO.CategoryDTO;
import com.martinmsq.store.DTO.ProductDTO;
import com.martinmsq.store.models.Product;
import com.martinmsq.store.repo.ProductRepository;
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

    private ProductDTO convertToDTO(Product product) {
        List<CategoryDTO> categoryDTOs = null;
        if (product.getCategories() != null) {
            categoryDTOs = product.getCategories().stream()
                    .map(c -> new CategoryDTO(c.getId(), c.getName()))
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
                .orElseThrow(() -> new RuntimeException("Product not found or not enabled"));
        return convertToDTO(product);
    }

    public List<ProductDTO> getProductByTitleService(String title) {
        return productRepository.findByTitleAndEnabledTrue(title)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<ProductDTO> getAllProductsEnabledService() {
        return productRepository.findByEnabled(true)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByCategoryIdService(UUID categoryId) {
        return productRepository.findByCategories_IdAndEnabledTrue(categoryId)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByPriceLessThanOrEqualService(BigDecimal price) {
        return productRepository.findByPriceLessThanEqualAndEnabledTrue(price)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByPriceAndCategoryService(BigDecimal price, UUID categoryId) {
        return productRepository.findByPriceLessThanEqualAndCategories_IdAndEnabledTrue(price, categoryId)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // ADMIN SERVICES

    public List<ProductDTO> getAllProductsAdminService() {
        return productRepository.findAll()
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByEnabledAdminService(Boolean enabled) {
        return productRepository.findByEnabled(enabled)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public ProductDTO createProductAdminService(Product product) {
        product.setId(null);
        Product savedProduct = productRepository.save(product);
        return convertToDTO(savedProduct);
    }

    public void updateProductAdminService(UUID id, Product product) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        existingProduct.setTitle(product.getTitle());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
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
                .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.delete(product);
    }
}
