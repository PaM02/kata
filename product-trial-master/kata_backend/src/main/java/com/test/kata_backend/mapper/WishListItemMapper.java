package com.test.kata_backend.mapper;

import com.test.kata_backend.dto.request.WishListItemRequest;
import com.test.kata_backend.dto.response.WishListItemResponse;
import com.test.kata_backend.entity.WishListItemEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper
public interface WishListItemMapper {

    @Mapping(target = "id", ignore = true)
    WishListItemEntity toEntity(WishListItemRequest request);

    WishListItemResponse toResponse(WishListItemEntity entity);

    List<WishListItemResponse> toResponseList(List<WishListItemEntity> entities);
}
