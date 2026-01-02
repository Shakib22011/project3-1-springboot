package com.example.inventory.controller;

import com.example.inventory.entity.Stock;
import com.example.inventory.service.StockService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    // Increase stock
    @PostMapping("/increase")
    public String increaseStock(@RequestParam Long productId,
                                @RequestParam Integer quantity,
                                @RequestParam(required = false) String supplierName) {
        return stockService.increaseStock(productId, quantity, supplierName);
    }

    // Decrease stock
    @PostMapping("/decrease")
    public String decreaseStock(@RequestParam Long productId,
                                @RequestParam Integer quantity) {
        return stockService.decreaseStock(productId, quantity);
    }

    // Get all stock records
    @GetMapping("/list")
    public List<Stock> getAllStock() {
        return stockService.getAllStock();
    }

    // Get stock history of specific product
    @GetMapping("/product/{id}")
    public List<Stock> getStockByProduct(@PathVariable Long id) {
        return stockService.getStockByProduct(id);
    }
}
