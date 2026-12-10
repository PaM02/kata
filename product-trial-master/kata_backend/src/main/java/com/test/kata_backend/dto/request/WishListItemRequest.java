package com.test.kata_backend.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record WishListItemRequest(
        @NotNull Integer userId,
        @NotNull Integer productId
) {
}
