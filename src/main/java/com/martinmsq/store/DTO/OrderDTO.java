package com.martinmsq.store.DTO;

import com.martinmsq.store.models.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {
    private UUID id;
    private UUID userId;
    private BigDecimal total;
    private OrderStatus status;
    private LocalDateTime purchasedAt;
    private List<OrderItemDTO> orderItems;
}
