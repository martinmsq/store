package com.martinmsq.store.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OrderDTO(
        UUID id,
        String customerName,
        String customerEmail,
        String customerPhone,

        // MERCADO PAGO
        String mpPaymentId,
        String mpPaymentStatus,

        BigDecimal total,
        LocalDateTime purchasedAt,
        List<OrderItemDTO> orderItems
) {}
