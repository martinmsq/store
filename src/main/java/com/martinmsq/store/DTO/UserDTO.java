package com.martinmsq.store.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UserDTO {
    @NotBlank
    @Size(min = 4, max = 20, message = "The username must be between 4 and 20 characters long.")
    private String username;

    @Email
    @NotBlank
    private String email;
}
