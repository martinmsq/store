package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.ProductDTO;
import com.martinmsq.store.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Tag(name = "Product", description = "Controller for managing products")
@RestController
@RequestMapping("api")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // USER ENDPOINTS

    @Operation(summary = "Get product by ID", description = "Retrieve a product by its unique ID.")
    @GetMapping("/products/id/{id}")
    public ResponseEntity<ProductDTO> getProductByIdController(
            @Parameter(description = "Product unique identifier") @PathVariable String id) {
        ProductDTO product = productService.getProductByIdService(UUID.fromString(id));
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

    @Operation(summary = "Get products by title", description = "Retrieve products by title.")
    @GetMapping("/products/title/{title}")
    public ResponseEntity<List<ProductDTO>> getProductByTitleController(
            @Parameter(description = "Product title") @PathVariable String title) {
        List<ProductDTO> products = productService.getProductByTitleService(title);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @Operation(summary = "Get all enabled products", description = "Retrieve a paginated list of all enabled products.")
    @GetMapping("/products/enabled")
    public ResponseEntity<Page<ProductDTO>> getAllProductsEnabledController(
            @ParameterObject
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getAllProductsEnabledService(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @Operation(summary = "Get products by category", description = "Retrieve paginated products by category ID.")
    @GetMapping("/products/category/{categoryId}")
    public ResponseEntity<Page<ProductDTO>> getProductsByCategoryIdController(
            @Parameter(description = "Category unique identifier") @PathVariable UUID categoryId,
            @ParameterObject
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getProductsByCategoryIdService(categoryId, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @Operation(summary = "Get products by price", description = "Retrieve paginated products with price less than or equal to value.")
    @GetMapping("/products/price/{price}")
    public ResponseEntity<Page<ProductDTO>> getProductsByPriceLessThanOrEqualController(
            @Parameter(description = "Maximum price to filter by") @PathVariable BigDecimal price,
            @ParameterObject
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getProductsByPriceLessThanOrEqualService(price, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @Operation(summary = "Get products by price and category", description = "Retrieve paginated products by price and category.")
    @GetMapping("/products/price/{price}/category/{categoryId}")
    public ResponseEntity<Page<ProductDTO>> getProductsByPriceAndCategoryController(
            @Parameter(description = "Maximum price to filter by") @PathVariable BigDecimal price,
            @Parameter(description = "Category unique identifier") @PathVariable UUID categoryId,
            @ParameterObject
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getProductsByPriceAndCategoryService(price, categoryId, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    //ADMIN ENDPOINTS

    @Operation(summary = "Get all products", description = "Retrieve a paginated list of all products (admin).")
    @GetMapping("/admin/products/all")
    public ResponseEntity<Page<ProductDTO>> getAllProductsAdminController(
            @ParameterObject
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getAllProductsAdminService(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @Operation(summary = "Get products by enabled status", description = "Retrieve paginated products by enabled status (admin).")
    @GetMapping("/admin/products/enabled/{enabled}")
    public ResponseEntity<Page<ProductDTO>> getProductsByEnabledAdminController(
            @Parameter(description = "Enabled status (true/false)") @PathVariable Boolean enabled,
            @ParameterObject
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getProductsByEnabledAdminService(enabled, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @Operation(summary = "Create a product", description = "Create a new product (admin).")
    @PostMapping("/admin/products/create")
    public ResponseEntity<ProductDTO> createProductAdminController(@Valid @RequestBody ProductDTO product) {
        ProductDTO createdProduct = productService.createProductAdminService(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    @Operation(summary = "Update a product", description = "Update an existing product (admin).")
    @PutMapping("/admin/products/update/{id}")
    public ResponseEntity<String> updateProductAdminController(
            @Parameter(description = "Product unique identifier") @PathVariable UUID id,
            @Valid @RequestBody ProductDTO product) {
        productService.updateProductAdminService(id, product);
        return ResponseEntity.status(HttpStatus.OK).body("Product updated successfully");
    }

    @Operation(summary = "Delete a product", description = "Delete a product by its unique ID (admin).")
    @DeleteMapping("/admin/products/delete/{id}")
    public ResponseEntity<String> deleteProductAdminController(
            @Parameter(description = "Product unique identifier") @PathVariable UUID id) {
        productService.deleteProductAdminService(id);
        return ResponseEntity.status(HttpStatus.OK).body("Product deleted successfully");
    }
}
