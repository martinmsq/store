package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.CartItemDTO;
import com.martinmsq.store.service.CartItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api")
public class CartItemController {

    private final CartItemService cartItemService;

    public CartItemController(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    // USER ENDPOINTS

    @GetMapping("/cartitems/id/{id}")
    public ResponseEntity<CartItemDTO> getCartItemByIdController(@PathVariable UUID id) {
        CartItemDTO cartItem = cartItemService.getCartItemByIdService(id);
        return ResponseEntity.status(HttpStatus.OK).body(cartItem);
    }

    @GetMapping("/cartitems/cart/{cartId}")
    public ResponseEntity<List<CartItemDTO>> getCartItemsByCartIdController(@PathVariable String cartId) {
        List<CartItemDTO> cartItems = cartItemService.getCartItemsByCartIdService(UUID.fromString(cartId));
        return ResponseEntity.status(HttpStatus.OK).body(cartItems);
    }

}
