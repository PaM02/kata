package com.test.kata_backend.service;

import com.test.kata_backend.constants.Messages;
import com.test.kata_backend.dto.request.WishListItemRequest;
import com.test.kata_backend.dto.response.WishListItemResponse;
import com.test.kata_backend.entity.WishListItemEntity;
import com.test.kata_backend.exception.ConflictException;
import com.test.kata_backend.exception.ResourceNotFoundException;
import com.test.kata_backend.mapper.WishListItemMapper;
import com.test.kata_backend.repository.WishListRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WishListItemService {

    private final WishListRepository wishListRepository;
    private final WishListItemMapper wishListItemMapper;
    private final ReferenceValidator referenceValidator;

    @Transactional
    public WishListItemResponse add(WishListItemRequest request) {
        referenceValidator.checkUserAndProductExist(request.userId(), request.productId());

        if (wishListRepository.findByProductIdAndUserId(request.productId(), request.userId()).isPresent()) {
            throw new ConflictException(Messages.WISH_ITEM_ALREADY_EXISTS);
        }

        WishListItemEntity saved = wishListRepository.save(wishListItemMapper.toEntity(request));
        return wishListItemMapper.toResponse(saved);
    }

    @Transactional
    public void delete(Integer id) {
        WishListItemEntity item = wishListRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Messages.WISH_ITEM_NOT_FOUND));
        wishListRepository.delete(item);
    }

    /** Renvoie une liste vide si la liste d'envies est vide. */
    public List<WishListItemResponse> findByUser(Integer userId) {
        return wishListItemMapper.toResponseList(wishListRepository.findByUserId(userId));
    }
}
