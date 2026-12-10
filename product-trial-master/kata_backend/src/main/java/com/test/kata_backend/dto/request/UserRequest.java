package com.test.kata_backend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record UserRequest(
        @NotBlank String username,
        String firstname,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 6) String password
) {
}
