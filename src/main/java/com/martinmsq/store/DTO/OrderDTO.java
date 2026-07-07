package com.martinmsq.store.DTO;

import com.martinmsq.store.models.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OrderDTO(
        UUID id,
        UUID userId,
        BigDecimal total,
        OrderStatus status,
        LocalDateTime purchasedAt,
        List<OrderItemDTO> orderItems
) {}
