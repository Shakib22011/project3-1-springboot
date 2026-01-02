//package com.example.inventory.service;
//
//import com.example.inventory.repository.ProductRepository;
//import org.springframework.stereotype.Service;
//
//@Service
//public class DashboardService {
//
//    private final ProductRepository productRepository;
//
//    public DashboardService(ProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }
//
//    // Total products
//    public long getTotalProductCount() {
//        return productRepository.count();
//    }
//
//    // Total stock quantity
//    public int getTotalStockQuantity() {
//        return productRepository.findAll()
//                .stream()
//                .mapToInt(p -> p.getStock())
//                .sum();
//    }
//
//    // Low stock products
//    public long getLowStockProductCount(int threshold) {
//        return productRepository.findAll()
//                .stream()
//                .filter(p -> p.getStock() <= threshold)
//                .count();
//    }
//}
package com.example.inventory.service;

import com.example.inventory.entity.Product;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final ProductRepository productRepository;

    public DashboardService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public long getTotalProductCount() {
        return productRepository.count();
    }

    public int getTotalStockQuantity() {
        return productRepository.findAll()
                .stream()
                .mapToInt(Product::getStock)
                .sum();
    }

    public long getLowStockProductCount(int threshold) {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getStock() <= threshold)
                .count();
    }
}
