package com.test.kata_backend.service;

import com.test.kata_backend.constants.Messages;
import com.test.kata_backend.exception.ResourceNotFoundException;
import com.test.kata_backend.repository.ProductRepository;
import com.test.kata_backend.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/** Vérifications partagées par le panier et la liste d'envies. */
@Component
@RequiredArgsConstructor
public class ReferenceValidator {

    private final UsersRepository usersRepository;
    private final ProductRepository productRepository;

    public void checkUserAndProductExist(Integer userId, Integer productId) {
        if (!usersRepository.existsById(userId)) {
            throw new ResourceNotFoundException(Messages.USER_NOT_FOUND + " (id: " + userId + ")");
        }
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException(Messages.PRODUCT_NOT_FOUND + " (id: " + productId + ")");
        }
    }
}
