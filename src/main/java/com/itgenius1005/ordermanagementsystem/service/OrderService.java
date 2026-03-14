package com.itgenius1005.ordermanagementsystem.service;

import com.itgenius1005.ordermanagementsystem.dto.CreateOrderRequest;
import com.itgenius1005.ordermanagementsystem.dto.OrderResponse;

public interface OrderService {
    OrderResponse createOrder(CreateOrderRequest request);

    OrderResponse getOrder(Long orderId);
}
