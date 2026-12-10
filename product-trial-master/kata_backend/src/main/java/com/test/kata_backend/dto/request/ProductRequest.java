package com.test.kata_backend.dto.request;

import com.test.kata_backend.entity.enums.InventoryStatus;
import jakarta.validation.constraints.*;
import lombok.Builder;

@Builder
public record ProductRequest(
        Integer id,
        @NotBlank String code,
        @NotBlank String name,
        String description,
        String image,
        String category,
        @NotNull @PositiveOrZero Integer price,
        @NotNull @PositiveOrZero Integer quantity,
        String internalReference,
        Integer shellId,
        InventoryStatus inventoryStatus,
        @Min(0) @Max(5) Integer rating
) {
}
