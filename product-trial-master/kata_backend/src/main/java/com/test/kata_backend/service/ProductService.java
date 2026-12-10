package com.test.kata_backend.service;

import com.test.kata_backend.constants.Messages;
import com.test.kata_backend.dto.request.ProductRequest;
import com.test.kata_backend.dto.response.ProductResponse;
import com.test.kata_backend.entity.ProductEntity;
import com.test.kata_backend.exception.ResourceNotFoundException;
import com.test.kata_backend.mapper.ProductMapper;
import com.test.kata_backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public List<ProductResponse> findAll() {
        return productMapper.toResponseList(productRepository.findAll());
    }

    public ProductResponse findById(Integer id) {
        return productMapper.toResponse(getProductOrThrow(id));
    }

    @Transactional
    public ProductResponse create(ProductRequest request) {
        ProductEntity product = productRepository.save(productMapper.toEntity(request));
        return productMapper.toResponse(product);
    }

    @Transactional
    public ProductResponse update(Integer id, ProductRequest request) {
        ProductEntity product = getProductOrThrow(id);
        productMapper.updateEntity(request, product);
        // saveAndFlush : déclenche @UpdateTimestamp avant de construire la réponse
        return productMapper.toResponse(productRepository.saveAndFlush(product));
    }

    @Transactional
    public void delete(Integer id) {
        productRepository.delete(getProductOrThrow(id));
    }

    private ProductEntity getProductOrThrow(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Messages.PRODUCT_NOT_FOUND + " (id: " + id + ")"));
    }
}
