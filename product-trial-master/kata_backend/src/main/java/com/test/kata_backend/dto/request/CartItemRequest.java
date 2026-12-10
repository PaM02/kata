package com.test.kata_backend.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

@Builder
public record CartItemRequest(
        @NotNull Integer userId,
        @NotNull Integer productId,
        @NotNull @Positive Integer quantity
) {
}
