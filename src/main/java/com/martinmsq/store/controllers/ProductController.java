package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.ProductDTO;
import com.martinmsq.store.models.Product;
import com.martinmsq.store.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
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

@RestController
@RequestMapping("api")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // USER ENDPOINTS

    @GetMapping("/products/id/{id}")
    public ResponseEntity<ProductDTO> getProductByIdController(@PathVariable String id) {
        ProductDTO product = productService.getProductByIdService(UUID.fromString(id));
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

    @GetMapping("/products/title/{title}")
    public ResponseEntity<List<ProductDTO>> getProductByTitleController(@PathVariable String title) {
        List<ProductDTO> products = productService.getProductByTitleService(title);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/products/enabled")
    public ResponseEntity<Page<ProductDTO>> getAllProductsEnabledController(
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getAllProductsEnabledService(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/products/category/{categoryId}")
    public ResponseEntity<Page<ProductDTO>> getProductsByCategoryIdController(
            @PathVariable UUID categoryId,
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getProductsByCategoryIdService(categoryId, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/products/price/{price}")
    public ResponseEntity<Page<ProductDTO>> getProductsByPriceLessThanOrEqualController(
            @PathVariable BigDecimal price,
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getProductsByPriceLessThanOrEqualService(price, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/products/price/{price}/category/{categoryId}")
    public ResponseEntity<Page<ProductDTO>> getProductsByPriceAndCategoryController(
            @PathVariable BigDecimal price,
            @PathVariable UUID categoryId,
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getProductsByPriceAndCategoryService(price, categoryId, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    //ADMIN ENDPOINTS

    @GetMapping("/admin/products/all")
    public ResponseEntity<Page<ProductDTO>> getAllProductsAdminController(
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getAllProductsAdminService(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/admin/products/enabled/{enabled}")
    public ResponseEntity<Page<ProductDTO>> getProductsByEnabledAdminController(
            @PathVariable Boolean enabled,
            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<ProductDTO> products = productService.getProductsByEnabledAdminService(enabled, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @PostMapping("/admin/products/create")
    public ResponseEntity<ProductDTO> createProductAdminController(@Valid @RequestBody ProductDTO product) {
        ProductDTO createdProduct = productService.createProductAdminService(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    @PutMapping("/admin/products/update/{id}")
    public ResponseEntity<String> updateProductAdminController(@PathVariable UUID id, @Valid @RequestBody ProductDTO product) {
        productService.updateProductAdminService(id, product);
        return ResponseEntity.status(HttpStatus.OK).body("Product updated successfully");
    }

    @DeleteMapping("/admin/products/delete/{id}")
    public ResponseEntity<String> deleteProductAdminController(@PathVariable UUID id) {
        productService.deleteProductAdminService(id);
        return ResponseEntity.status(HttpStatus.OK).body("Product deleted successfully");
    }
}
