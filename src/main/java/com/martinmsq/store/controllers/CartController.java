package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.AddToCartDTO;
import com.martinmsq.store.DTO.CartDTO;
import com.martinmsq.store.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "Cart", description = "Controller for managing carts")
@RestController
@RequestMapping("api")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    // USER ENDPOINTS

    @Operation(summary = "Get cart by ID", description = "Retrieve a cart by its unique ID.")
    @GetMapping("/carts/id/{id}")
    public ResponseEntity<CartDTO> getCartByIdController(
            @Parameter(description = "Cart unique identifier") @PathVariable UUID id) {
        CartDTO cart = cartService.getCartByIdService(id);
        return ResponseEntity.status(HttpStatus.OK).body(cart);
    }

    @Operation(summary = "Get cart by user ID", description = "Retrieve a cart by the user's unique ID.")
    @GetMapping("/carts/user/{userId}")
    public ResponseEntity<CartDTO> getCartByUserIdController(
            @Parameter(description = "User unique identifier") @PathVariable UUID userId) {
        CartDTO cart = cartService.getCartByUserIdService(userId);
        return ResponseEntity.status(HttpStatus.OK).body(cart);
    }

    @Operation(summary = "Add item to cart", description = "Add a product to the user's cart.")
    @PostMapping("/carts/user/{userId}/items")
    public ResponseEntity<CartDTO> addItemToCartController(
            @Parameter(description = "User unique identifier") @PathVariable UUID userId,
            @RequestBody AddToCartDTO request) {
        CartDTO cart = cartService.addItemToCartService(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }

    @Operation(summary = "Update item quantity", description = "Update the quantity of a product in the user's cart.")
    @PutMapping("/carts/user/{userId}/items/{productId}")
    public ResponseEntity<CartDTO> updateItemQuantityController(
            @Parameter(description = "User unique identifier") @PathVariable UUID userId,
            @Parameter(description = "Product unique identifier") @PathVariable UUID productId,
            @RequestBody Integer quantity) {
        CartDTO cart = cartService.updateItemQuantityService(userId, productId, quantity);
        return ResponseEntity.status(HttpStatus.OK).body(cart);
    }

    @Operation(summary = "Remove item from cart", description = "Remove a product from the user's cart.")
    @DeleteMapping("/carts/user/{userId}/items/{productId}")
    public ResponseEntity<String> removeItemFromCartController(
            @Parameter(description = "User unique identifier") @PathVariable String userId,
            @Parameter(description = "Product unique identifier") @PathVariable String productId) {
        cartService.removeItemFromCartService(UUID.fromString(userId), UUID.fromString(productId));
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Remove from cart successfully");
    }

    @Operation(summary = "Empty cart", description = "Remove all items from the user's cart.")
    @DeleteMapping("/carts/user/{userId}/items")
    public ResponseEntity<String> emptyCartController(
            @Parameter(description = "User unique identifier") @PathVariable String userId) {
        cartService.emptyCartService(UUID.fromString(userId));
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Cart emptied successfully");
    }

    //ADMIN ENDPOINTS

    @Operation(summary = "Get cart by username", description = "Retrieve a cart by the username (admin).")
    @GetMapping("/admin/carts/username/{username}")
    public ResponseEntity<CartDTO> getCartByUsernameAdminController(
            @Parameter(description = "Username") @PathVariable String username) {
        CartDTO cart = cartService.getCartByUsernameAdminService(username);
        return ResponseEntity.status(HttpStatus.OK).body(cart);
    }

}
