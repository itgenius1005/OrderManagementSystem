package com.itgenius1005.ordermanagementsystem.service.impl;

import com.itgenius1005.ordermanagementsystem.domain.Order;
import com.itgenius1005.ordermanagementsystem.domain.OrderStatus;
import com.itgenius1005.ordermanagementsystem.domain.Product;
import com.itgenius1005.ordermanagementsystem.domain.Stock;
import com.itgenius1005.ordermanagementsystem.dto.CreateOrderRequest;
import com.itgenius1005.ordermanagementsystem.dto.OrderResponse;
import com.itgenius1005.ordermanagementsystem.exception.OutOfStockException;
import com.itgenius1005.ordermanagementsystem.repository.OrderRepository;
import com.itgenius1005.ordermanagementsystem.repository.StockRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private StockRepository stockRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    @Test
    @DisplayName("BVA: 재고가 1개이고 주문 수량이 1개면 주문에 성공한다")
    void createOrder_shouldSucceed_whenStockIsOneAndOrderQtyIsOne() {
        Product product = new Product("keyboard", BigDecimal.valueOf(10000));
        ReflectionTestUtils.setField(product, "id", 1L);

        Stock stock = new Stock(product, 1);
        ReflectionTestUtils.setField(stock, "id", 10L);

        CreateOrderRequest request = new CreateOrderRequest(1L, 1);

        Order persisted = new Order(
                product,
                1,
                BigDecimal.valueOf(10000),
                BigDecimal.valueOf(10000),
                OrderStatus.CREATED,
                LocalDateTime.now()
        );
        ReflectionTestUtils.setField(persisted, "id", 100L);

        when(stockRepository.findByProductIdForUpdate(1L)).thenReturn(Optional.of(stock));
        when(orderRepository.save(any(Order.class))).thenReturn(persisted);

        OrderResponse response = orderService.createOrder(request);

        assertEquals(100L, response.id());
        assertEquals(1L, response.productId());
        assertEquals(1, response.quantity());
        assertEquals(BigDecimal.valueOf(10000), response.unitPrice());
        assertEquals(BigDecimal.valueOf(10000), response.totalPrice());
        assertEquals(OrderStatus.CREATED, response.status());
        assertEquals(0, stock.getQuantity());

        verify(stockRepository).findByProductIdForUpdate(1L);
        verify(orderRepository).save(any(Order.class));
    }

    @Test
    @DisplayName("BVA: 재고가 0개이고 주문 수량이 1개면 OutOfStockException이 발생한다")
    void createOrder_shouldFail_whenStockIsZeroAndOrderQtyIsOne() {
        Product product = new Product("keyboard", BigDecimal.valueOf(10000));
        ReflectionTestUtils.setField(product, "id", 1L);

        Stock stock = new Stock(product, 0);
        CreateOrderRequest request = new CreateOrderRequest(1L, 1);

        when(stockRepository.findByProductIdForUpdate(1L)).thenReturn(Optional.of(stock));

        assertThrows(OutOfStockException.class, () -> orderService.createOrder(request));
        assertEquals(0, stock.getQuantity());

        verify(stockRepository).findByProductIdForUpdate(1L);
        verify(orderRepository, never()).save(any(Order.class));
    }
}
