package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.ProductDTO;
import com.martinmsq.store.models.Product;
import com.martinmsq.store.service.ProductService;
import jakarta.validation.Valid;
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
        return ResponseEntity.ok(product);
    }

    @GetMapping("/products/title/{title}")
    public ResponseEntity<List<ProductDTO>> getProductByTitleController(@PathVariable String title) {
        List<ProductDTO> products = productService.getProductByTitleService(title);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/products/enabled")
    public ResponseEntity<List<ProductDTO>> getAllProductsEnabledController() {
        List<ProductDTO> products = productService.getAllProductsEnabledService();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/products/category/{categoryId}")
    public ResponseEntity<List<ProductDTO>> getProductsByCategoryIdController(@PathVariable String categoryId) {
        List<ProductDTO> products = productService.getProductsByCategoryIdService(UUID.fromString(categoryId));
        return ResponseEntity.ok(products);
    }

    @GetMapping("/products/price/{price}")
    public ResponseEntity<List<ProductDTO>> getProductsByPriceLessThanOrEqualController(@PathVariable BigDecimal price) {
        List<ProductDTO> products = productService.getProductsByPriceLessThanOrEqualService(price);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/products/price/{price}/category/{categoryId}")
    public ResponseEntity<List<ProductDTO>> getProductsByPriceAndCategoryController(@PathVariable BigDecimal price, @PathVariable String categoryId) {
        List<ProductDTO> products = productService.getProductsByPriceAndCategoryService(price, UUID.fromString(categoryId));
        return ResponseEntity.ok(products);
    }

    //ADMIN ENDPOINTS

    @GetMapping("/admin/products/all")
    public ResponseEntity<List<ProductDTO>> getAllProductsAdminController() {
        List<ProductDTO> products = productService.getAllProductsAdminService();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/admin/products/enabled/{enabled}")
    public ResponseEntity<List<ProductDTO>> getProductsByEnabledAdminController(@PathVariable Boolean enabled) {
        List<ProductDTO> products = productService.getProductsByEnabledAdminService(enabled);
        return ResponseEntity.ok(products);
    }

    @PostMapping("/admin/products/create")
    public ResponseEntity<ProductDTO> createProductAdminController(@Valid @RequestBody Product product) {
        ProductDTO createdProduct = productService.createProductAdminService(product);
        return ResponseEntity.ok(createdProduct);
    }

    @PutMapping("/admin/products/update/{id}")
    public ResponseEntity<String> updateProductAdminController(@PathVariable String id, @Valid @RequestBody Product product) {
        productService.updateProductAdminService(UUID.fromString(id), product);
        return ResponseEntity.ok("Product updated successfully");
    }

    @DeleteMapping("/admin/products/delete/{id}")
    public ResponseEntity<String> deleteProductAdminController(@PathVariable String id) {
        productService.deleteProductAdminService(UUID.fromString(id));
        return ResponseEntity.ok("Product deleted successfully");
    }

}
