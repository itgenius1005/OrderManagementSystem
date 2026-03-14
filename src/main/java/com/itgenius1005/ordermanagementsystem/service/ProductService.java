package com.itgenius1005.ordermanagementsystem.service;

import com.itgenius1005.ordermanagementsystem.dto.CreateProductRequest;
import com.itgenius1005.ordermanagementsystem.dto.ProductResponse;

public interface ProductService {
    ProductResponse createProduct(CreateProductRequest request);

    ProductResponse getProduct(Long productId);
}
