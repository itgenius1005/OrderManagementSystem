package com.itgenius1005.ordermanagementsystem.service.impl;

import com.itgenius1005.ordermanagementsystem.domain.Order;
import com.itgenius1005.ordermanagementsystem.domain.OrderStatus;
import com.itgenius1005.ordermanagementsystem.domain.Product;
import com.itgenius1005.ordermanagementsystem.domain.Stock;
import com.itgenius1005.ordermanagementsystem.dto.CreateOrderRequest;
import com.itgenius1005.ordermanagementsystem.dto.OrderResponse;
import com.itgenius1005.ordermanagementsystem.exception.OutOfStockException;
import com.itgenius1005.ordermanagementsystem.exception.ResourceNotFoundException;
import com.itgenius1005.ordermanagementsystem.repository.OrderRepository;
import com.itgenius1005.ordermanagementsystem.repository.StockRepository;
import com.itgenius1005.ordermanagementsystem.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final StockRepository stockRepository;

    public OrderServiceImpl(OrderRepository orderRepository, StockRepository stockRepository) {
        this.orderRepository = orderRepository;
        this.stockRepository = stockRepository;
    }

    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {
        Stock stock = stockRepository.findByProductIdForUpdate(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("재고를 찾을 수 없습니다. productId=" + request.productId()));

        validateAvailableStock(stock, request.quantity());

        Product product = stock.getProduct();
        stock.decrease(request.quantity());

        BigDecimal unitPrice = product.getPrice();
        BigDecimal totalPrice = unitPrice.multiply(BigDecimal.valueOf(request.quantity()));

        Order order = new Order(
                product,
                request.quantity(),
                unitPrice,
                totalPrice,
                OrderStatus.CREATED,
                LocalDateTime.now()
        );

        Order saved = orderRepository.save(order);
        return toResponse(saved);
    }

    private void validateAvailableStock(Stock stock, Integer orderQuantity) {
        if (stock.getQuantity() < orderQuantity) {
            throw new OutOfStockException(
                    "재고가 부족합니다. 현재 재고=" + stock.getQuantity() + ", 요청 수량=" + orderQuantity
            );
        }
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("주문을 찾을 수 없습니다. id=" + orderId));

        return toResponse(order);
    }

    private OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getProduct().getId(),
                order.getProduct().getName(),
                order.getQuantity(),
                order.getUnitPrice(),
                order.getTotalPrice(),
                order.getStatus(),
                order.getOrderedAt()
        );
    }
}
