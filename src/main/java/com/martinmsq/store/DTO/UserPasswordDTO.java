package com.martinmsq.store.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UserPasswordDTO(
        @NotBlank
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]{8,}$",
                message = "The password must be at least 8 characters long, with one uppercase letter, one lowercase letter, and one number."
        )
        String password
) {}
