package com.itgenius1005.ordermanagementsystem.dto;

public record StockResponse(
        Long id,
        Long productId,
        Integer quantity
) {
}
