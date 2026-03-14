package com.itgenius1005.ordermanagementsystem.service.impl;

import com.itgenius1005.ordermanagementsystem.domain.Product;
import com.itgenius1005.ordermanagementsystem.domain.Stock;
import com.itgenius1005.ordermanagementsystem.dto.CreateStockRequest;
import com.itgenius1005.ordermanagementsystem.dto.StockResponse;
import com.itgenius1005.ordermanagementsystem.exception.ResourceNotFoundException;
import com.itgenius1005.ordermanagementsystem.repository.ProductRepository;
import com.itgenius1005.ordermanagementsystem.repository.StockRepository;
import com.itgenius1005.ordermanagementsystem.service.StockService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StockServiceImpl implements StockService {

    private final ProductRepository productRepository;
    private final StockRepository stockRepository;

    public StockServiceImpl(ProductRepository productRepository, StockRepository stockRepository) {
        this.productRepository = productRepository;
        this.stockRepository = stockRepository;
    }

    @Override
    public StockResponse createOrUpdateStock(CreateStockRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("상품을 찾을 수 없습니다. id=" + request.productId()));

        Stock stock = stockRepository.findByProductId(request.productId())
                .map(existing -> {
                    int amountToIncrease = request.quantity() - existing.getQuantity();
                    existing.increase(amountToIncrease);
                    return existing;
                })
                .orElseGet(() -> new Stock(product, request.quantity()));

        Stock saved = stockRepository.save(stock);
        return new StockResponse(saved.getId(), saved.getProduct().getId(), saved.getQuantity());
    }

    @Override
    @Transactional(readOnly = true)
    public StockResponse getStockByProductId(Long productId) {
        Stock stock = stockRepository.findByProductId(productId)
                .orElseThrow(() -> new ResourceNotFoundException("재고를 찾을 수 없습니다. productId=" + productId));

        return new StockResponse(stock.getId(), stock.getProduct().getId(), stock.getQuantity());
    }
}
