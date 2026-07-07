package com.martinmsq.store.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserDTO(
        @NotBlank
        String username,
        @Email
        @NotBlank
        String email
) {}
