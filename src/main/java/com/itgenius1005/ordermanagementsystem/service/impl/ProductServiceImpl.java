package com.itgenius1005.ordermanagementsystem.service.impl;

import com.itgenius1005.ordermanagementsystem.domain.Product;
import com.itgenius1005.ordermanagementsystem.dto.CreateProductRequest;
import com.itgenius1005.ordermanagementsystem.dto.ProductResponse;
import com.itgenius1005.ordermanagementsystem.exception.ResourceNotFoundException;
import com.itgenius1005.ordermanagementsystem.repository.ProductRepository;
import com.itgenius1005.ordermanagementsystem.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponse createProduct(CreateProductRequest request) {
        Product saved = productRepository.save(new Product(request.name(), request.price()));
        return new ProductResponse(saved.getId(), saved.getName(), saved.getPrice());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("상품을 찾을 수 없습니다. id=" + productId));

        return new ProductResponse(product.getId(), product.getName(), product.getPrice());
    }
}
