package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.CartItemDTO;
import com.martinmsq.store.service.CartItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "CartItem", description = "Controller for managing cart items")
@RestController
@RequestMapping("api")
public class CartItemController {

    private final CartItemService cartItemService;

    public CartItemController(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    // USER ENDPOINTS

    @Operation(summary = "Get cart item by ID", description = "Retrieve a cart item by its unique ID.")
    @GetMapping("/cartitems/id/{id}")
    public ResponseEntity<CartItemDTO> getCartItemByIdController(@PathVariable UUID id) {
        CartItemDTO cartItem = cartItemService.getCartItemByIdService(id);
        return ResponseEntity.status(HttpStatus.OK).body(cartItem);
    }

    @Operation(summary = "Get cart items by cart ID", description = "Retrieve all cart items for a given cart.")
    @GetMapping("/cartitems/cart/{cartId}")
    public ResponseEntity<List<CartItemDTO>> getCartItemsByCartIdController(@PathVariable String cartId) {
        List<CartItemDTO> cartItems = cartItemService.getCartItemsByCartIdService(UUID.fromString(cartId));
        return ResponseEntity.status(HttpStatus.OK).body(cartItems);
    }

}
