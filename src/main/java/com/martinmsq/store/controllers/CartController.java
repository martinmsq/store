package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.AddToCartDTO;
import com.martinmsq.store.DTO.CartDTO;
import com.martinmsq.store.service.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("api")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // USER ENDPOINTS

    @GetMapping("/carts/id/{id}")
    public ResponseEntity<CartDTO> getCartByIdController(@PathVariable UUID id) {
        CartDTO cart = cartService.getCartByIdService(id);
        return ResponseEntity.status(HttpStatus.OK).body(cart);
    }

    @GetMapping("/carts/user/{userId}")
    public ResponseEntity<CartDTO> getCartByUserIdController(@PathVariable UUID userId) {
        CartDTO cart = cartService.getCartByUserIdService(userId);
        return ResponseEntity.status(HttpStatus.OK).body(cart);
    }

    @PostMapping("/carts/user/{userId}/items")
    public ResponseEntity<CartDTO> addItemToCartController(@PathVariable UUID userId, @RequestBody AddToCartDTO request) {
        CartDTO cart = cartService.addItemToCartService(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }

    @PutMapping("/carts/user/{userId}/items/{productId}")
    public ResponseEntity<CartDTO> updateItemQuantityController(@PathVariable UUID userId, @PathVariable UUID productId, @RequestBody Integer quantity) {
        CartDTO cart = cartService.updateItemQuantityService(userId, productId, quantity);
        return ResponseEntity.status(HttpStatus.OK).body(cart);
    }

    @DeleteMapping("/carts/user/{userId}/items/{productId}")
    public ResponseEntity<String> removeItemFromCartController(@PathVariable String userId, @PathVariable String productId) {
        cartService.removeItemFromCartService(UUID.fromString(userId), UUID.fromString(productId));
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Remove from cart successfully");
    }

    @DeleteMapping("/carts/user/{userId}/items")
    public ResponseEntity<String> emptyCartController(@PathVariable String userId) {
        cartService.emptyCartService(UUID.fromString(userId));
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Cart emptied successfully");
    }

    //ADMIN ENDPOINTS

    @GetMapping("/admin/carts/username/{username}")
    public ResponseEntity<CartDTO> getCartByUsernameAdminController(@PathVariable String username) {
        CartDTO cart = cartService.getCartByUsernameAdminService(username);
        return ResponseEntity.status(HttpStatus.OK).body(cart);
    }

}
