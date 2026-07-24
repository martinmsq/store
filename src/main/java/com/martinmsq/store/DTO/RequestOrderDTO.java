package com.martinmsq.store.DTO;

import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.UUID;

public record RequestOrderDTO(
        UUID id,
        @NotBlank
        String customerName,
        @NotBlank
        String customerEmail,
        @NotBlank
        String customerPhone,
        List<CartItemDTO> cartItems
) {}
