package com.martinmsq.store.DTO;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderItemDTO(
        UUID id,
        Integer quantity,
        BigDecimal purchaseAtPrice,
        ProductDTO product
) {}
