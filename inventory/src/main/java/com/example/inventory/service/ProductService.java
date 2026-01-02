
package com.example.inventory.service;

import com.example.inventory.entity.Category;
import com.example.inventory.entity.Product;
import com.example.inventory.repository.CategoryRepository;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    // Add product
    public String addProduct(String name, Long categoryId) {
        Category category = null;
        if(categoryId != null) {
            category = categoryRepository.findById(categoryId).orElse(null);
        }

        Product product = new Product();
        product.setName(name);
        product.setCategory(category);
        product.setStock(0);

        productRepository.save(product);
        return "Product added successfully";
    }

    // Edit product
    public String editProduct(Long productId, String name, Long categoryId) {
        Optional<Product> productOpt = productRepository.findById(productId);
        if(productOpt.isEmpty()) return "Product not found";

        Product product = productOpt.get();
        product.setName(name);

        if(categoryId != null) {
            Category category = categoryRepository.findById(categoryId).orElse(null);
            product.setCategory(category);
        } else {
            product.setCategory(null);
        }

        productRepository.save(product);
        return "Product updated successfully";
    }

    // Delete product
    public String deleteProduct(Long productId) {
        Optional<Product> productOpt = productRepository.findById(productId);
        if(productOpt.isEmpty()) return "Product not found";

        productRepository.delete(productOpt.get());
        return "Product deleted successfully";
    }

    // List all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Search by name
    public List<Product> searchByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    // Search by category
    public List<Product> searchByCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId).orElse(null);
        if(category == null) return List.of();
        return productRepository.findByCategory(category);
    }

    // Products with no category
    public List<Product> searchNoCategory() {
        return productRepository.findByCategoryIsNull();
    }
}
