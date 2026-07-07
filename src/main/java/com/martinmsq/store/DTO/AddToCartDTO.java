package com.martinmsq.store.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record AddToCartDTO(
        @NotNull
        UUID productId,
        @NotNull
        @Positive
        Integer quantity
) {}
