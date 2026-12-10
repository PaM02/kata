package com.test.kata_backend.service;

import com.test.kata_backend.constants.Messages;
import com.test.kata_backend.dto.request.CartItemRequest;
import com.test.kata_backend.dto.response.CartItemResponse;
import com.test.kata_backend.entity.CartItemEntity;
import com.test.kata_backend.exception.ResourceNotFoundException;
import com.test.kata_backend.mapper.CartItemMapper;
import com.test.kata_backend.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CartItemService {

    private final CartItemRepository cartItemRepository;
    private final CartItemMapper cartItemMapper;
    private final ReferenceValidator referenceValidator;

    /** Ajoute le produit au panier, ou augmente sa quantité s'il y est déjà. */
    @Transactional
    public CartItemResponse add(CartItemRequest request) {
        referenceValidator.checkUserAndProductExist(request.userId(), request.productId());

        CartItemEntity cartItem = cartItemRepository
                .findByProductIdAndUserId(request.productId(), request.userId())
                .map(existing -> {
                    existing.setQuantity(existing.getQuantity() + request.quantity());
                    return existing;
                })
                .orElseGet(() -> cartItemMapper.toEntity(request));

        return cartItemMapper.toResponse(cartItemRepository.save(cartItem));
    }

    @Transactional
    public void delete(Integer id) {
        CartItemEntity cartItem = cartItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Messages.CART_ITEM_NOT_FOUND));
        cartItemRepository.delete(cartItem);
    }

    /** Renvoie une liste vide si le panier est vide. */
    public List<CartItemResponse> findByUser(Integer userId) {
        return cartItemMapper.toResponseList(cartItemRepository.findByUserId(userId));
    }
}
