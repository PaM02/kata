package com.test.kata_backend.dto.response;

public record CartItemResponse(Integer id, Integer userId, Integer productId, Integer quantity) {
}
