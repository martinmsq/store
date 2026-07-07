package com.martinmsq.store.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserRegisterDTO(
        @NotBlank
        @Size(min = 4, max = 20, message = "The username must be between 4 and 20 characters long.")
        String username,
        @Email
        @NotBlank
        String email,
        @NotBlank
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]{8,}$",
                message = "The password must be at least 8 characters long, with one uppercase letter, one lowercase letter, and one number."
        )
        String password
) {}
