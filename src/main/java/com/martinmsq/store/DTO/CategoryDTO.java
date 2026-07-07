package com.martinmsq.store.DTO;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record CategoryDTO(
        UUID id,
        @NotBlank
        String name
) {}
