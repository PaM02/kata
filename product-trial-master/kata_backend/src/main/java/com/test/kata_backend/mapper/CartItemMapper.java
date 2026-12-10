package com.test.kata_backend.mapper;

import com.test.kata_backend.dto.request.CartItemRequest;
import com.test.kata_backend.dto.response.CartItemResponse;
import com.test.kata_backend.entity.CartItemEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper
public interface CartItemMapper {

    @Mapping(target = "id", ignore = true)
    CartItemEntity toEntity(CartItemRequest request);

    CartItemResponse toResponse(CartItemEntity entity);

    List<CartItemResponse> toResponseList(List<CartItemEntity> entities);
}
