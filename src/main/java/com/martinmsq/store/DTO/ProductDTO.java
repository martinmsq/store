package com.martinmsq.store.DTO;

import com.martinmsq.store.models.Dimensions;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ProductDTO(
        UUID id,
        @NotBlank
        String title,
        String description,
        @NotNull
        BigDecimal price,
        Dimensions dimensions,
        Integer stock,
        String thumbnailUrl,
        String fileUrl,
        Long fileSize,
        String format,
        LocalDateTime createdAt,
        @NotNull
        Boolean enabled,
        List<CategoryDTO> categories
) {}
