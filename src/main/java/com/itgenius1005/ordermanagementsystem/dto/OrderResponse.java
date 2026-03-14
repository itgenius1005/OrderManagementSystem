package com.itgenius1005.ordermanagementsystem.dto;

import com.itgenius1005.ordermanagementsystem.domain.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderResponse(
        Long id,
        Long productId,
        String productName,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice,
        OrderStatus status,
        LocalDateTime orderedAt
) {
}
