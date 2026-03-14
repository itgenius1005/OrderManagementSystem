package com.itgenius1005.ordermanagementsystem.service;

import com.itgenius1005.ordermanagementsystem.dto.CreateStockRequest;
import com.itgenius1005.ordermanagementsystem.dto.StockResponse;

public interface StockService {
    StockResponse createOrUpdateStock(CreateStockRequest request);

    StockResponse getStockByProductId(Long productId);
}
