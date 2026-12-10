package com.test.kata_backend.dto.response;

import com.test.kata_backend.entity.enums.InventoryStatus;

import java.time.LocalDateTime;

public record ProductResponse(
        Integer id,
        String code,
        String name,
        String description,
        String image,
        String category,
        Integer price,
        Integer quantity,
        String internalReference,
        Integer shellId,
        InventoryStatus inventoryStatus,
        Integer rating,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
