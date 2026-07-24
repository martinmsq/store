package com.martinmsq.store.DTO;

import java.math.BigDecimal;
import java.util.UUID;

public record ResponseOrderDTO(
        UUID id,
        String customerName,
        String customerEmail,
        String customerPhone,
        String mpPreferenceId,
        BigDecimal total
) {}
