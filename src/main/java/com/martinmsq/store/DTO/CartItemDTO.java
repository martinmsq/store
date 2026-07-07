package com.martinmsq.store.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record CartItemDTO(
        UUID id,
        @NotNull
        @Positive
        Integer quantity,
        @NotNull
        ProductDTO product
) {}
