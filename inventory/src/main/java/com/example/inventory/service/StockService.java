package com.example.inventory.service;

import com.example.inventory.entity.Product;
import com.example.inventory.entity.Stock;
import com.example.inventory.repository.ProductRepository;
import com.example.inventory.repository.StockRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockService {

    private final StockRepository stockRepository;
    private final ProductRepository productRepository;

    public StockService(StockRepository stockRepository, ProductRepository productRepository) {
        this.stockRepository = stockRepository;
        this.productRepository = productRepository;
    }

    // Increase stock
    public String increaseStock(Long productId, Integer quantity, String supplierName) {
        Optional<Product> productOpt = productRepository.findById(productId);
        if (productOpt.isEmpty()) {
            return "Product not found";
        }

        Product product = productOpt.get();
        product.setStock(product.getStock() + quantity); // update product stock
        productRepository.save(product);

        Stock stock = new Stock(product, quantity, supplierName);
        stockRepository.save(stock);

        return "Stock increased successfully";
    }

    // Decrease stock
    public String decreaseStock(Long productId, Integer quantity) {
        Optional<Product> productOpt = productRepository.findById(productId);
        if (productOpt.isEmpty()) {
            return "Product not found";
        }

        Product product = productOpt.get();
        if (product.getStock() < quantity) {
            return "Insufficient stock";
        }

        product.setStock(product.getStock() - quantity);
        productRepository.save(product);

        Stock stock = new Stock(product, -quantity, "Manual adjustment");
        stockRepository.save(stock);

        return "Stock decreased successfully";
    }

    // Get all stock records
    public List<Stock> getAllStock() {
        return stockRepository.findAll();
    }

    // Get stock history for specific product
    public List<Stock> getStockByProduct(Long productId) {
        return stockRepository.findByProductId(productId);
    }
}
