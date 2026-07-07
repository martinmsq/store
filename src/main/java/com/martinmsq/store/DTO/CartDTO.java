package com.martinmsq.store.DTO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record CartDTO(
        UUID id,
        UUID userId,
        LocalDateTime lastUpdated,
        List<CartItemDTO> cartItems
) {}
