package com.martinmsq.store.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemDTO {
    private UUID id;
    private Integer quantity;
    private BigDecimal purchaseAtPrice;
    private ProductDTO product;
}
