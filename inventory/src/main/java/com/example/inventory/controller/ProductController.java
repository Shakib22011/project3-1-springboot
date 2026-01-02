//package com.example.inventory.controller;
//
//import com.example.inventory.entity.Product;
//import com.example.inventory.service.ProductService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/product")
//public class ProductController {
//
//    private final ProductService productService;
//
//    public ProductController(ProductService productService) {
//        this.productService = productService;
//    }
//
//    @PostMapping("/add")
//    public String addProduct(@RequestParam String name,
//                             @RequestParam(required = false) Long categoryId) {
//        return productService.addProduct(name, categoryId);
//    }
//
//    @PutMapping("/edit/{id}")
//    public String editProduct(@PathVariable Long id,
//                              @RequestParam String name,
//                              @RequestParam(required = false) Long categoryId) {
//        return productService.editProduct(id, name, categoryId);
//    }
//
//    @DeleteMapping("/delete/{id}")
//    public String deleteProduct(@PathVariable Long id) {
//        return productService.deleteProduct(id);
//    }
//
//    @GetMapping("/list")
//    public List<Product> listProducts() {
//        return productService.getAllProducts();
//    }
//
//    @GetMapping("/search/name")
//    public List<Product> searchByName(@RequestParam String name) {
//        return productService.searchByName(name);
//    }
//
//    @GetMapping("/search/category")
//    public List<Product> searchByCategory(@RequestParam Long categoryId) {
//        return productService.searchByCategory(categoryId);
//    }
//
//    @GetMapping("/search/no-category")
//    public List<Product> searchNoCategory() {
//        return productService.searchNoCategory();
//    }
//}
package com.example.inventory.controller;

import com.example.inventory.entity.Product;
import com.example.inventory.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/add")
    public String addProduct(@RequestParam String name,
                             @RequestParam(required = false) Long categoryId) {
        return productService.addProduct(name, categoryId);
    }

    @PutMapping("/edit/{id}")
    public String editProduct(@PathVariable Long id,
                              @RequestParam String name,
                              @RequestParam(required = false) Long categoryId) {
        return productService.editProduct(id, name, categoryId);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }

    @GetMapping("/list")
    public List<Product> listProducts() {
        return productService.getAllProducts();
    }
}
