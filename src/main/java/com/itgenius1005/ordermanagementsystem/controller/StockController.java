package com.itgenius1005.ordermanagementsystem.controller;

import com.itgenius1005.ordermanagementsystem.dto.CreateStockRequest;
import com.itgenius1005.ordermanagementsystem.dto.StockResponse;
import com.itgenius1005.ordermanagementsystem.service.StockService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stocks")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StockResponse createOrUpdateStock(@Valid @RequestBody CreateStockRequest request) {
        return stockService.createOrUpdateStock(request);
    }

    @GetMapping("/products/{productId}")
    public StockResponse getStockByProductId(@PathVariable Long productId) {
        return stockService.getStockByProductId(productId);
    }
}
