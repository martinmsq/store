package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.AddToCartDTO;
import com.martinmsq.store.DTO.CartDTO;
import com.martinmsq.store.service.CartService;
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
    public ResponseEntity<CartDTO> getCartByIdController(@PathVariable String id) {
        CartDTO cart = cartService.getCartByIdService(UUID.fromString(id));
        return ResponseEntity.ok(cart);
    }

    @GetMapping("/carts/user/{userId}")
    public ResponseEntity<CartDTO> getCartByUserIdController(@PathVariable String userId) {
        CartDTO cart = cartService.getCartByUserIdService(UUID.fromString(userId));
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/carts/user/{userId}/items")
    public ResponseEntity<CartDTO> addItemToCartController(@PathVariable String userId, @RequestBody AddToCartDTO request) {
        CartDTO cart = cartService.addItemToCartService(UUID.fromString(userId), request);
        return ResponseEntity.ok(cart);
    }

    @PutMapping("/carts/user/{userId}/items/{productId}")
    public ResponseEntity<CartDTO> updateItemQuantityController(@PathVariable String userId, @PathVariable String productId, @RequestBody Integer quantity) {
        CartDTO cart = cartService.updateItemQuantityService(UUID.fromString(userId), UUID.fromString(productId), quantity);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/carts/user/{userId}/items/{productId}")
    public ResponseEntity<String> removeItemFromCartController(@PathVariable String userId, @PathVariable String productId) {
        cartService.removeItemFromCartService(UUID.fromString(userId), UUID.fromString(productId));
        return ResponseEntity.ok("Item removed from cart successfully");
    }

    @DeleteMapping("/carts/user/{userId}/items")
    public ResponseEntity<CartDTO> emptyCartController(@PathVariable String userId) {
        CartDTO cart = cartService.emptyCartService(UUID.fromString(userId));
        return ResponseEntity.ok(cart);
    }

    //ADMIN ENDPOINTS

    @GetMapping("/admin/carts/username/{username}")
    public ResponseEntity<CartDTO> getCartByUsernameAdminController(@PathVariable String username) {
        CartDTO cart = cartService.getCartByUsernameAdminService(username);
        return ResponseEntity.ok(cart);
    }

}
