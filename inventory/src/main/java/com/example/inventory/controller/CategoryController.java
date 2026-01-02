package com.example.inventory.controller;

import com.example.inventory.entity.Category;
import com.example.inventory.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // Add category
    @PostMapping("/add")
    public String addCategory(@RequestParam String name) {
        return categoryService.addCategory(name);
    }

    // Edit category
    @PutMapping("/edit/{id}")
    public String editCategory(@PathVariable Long id, @RequestParam String name) {
        return categoryService.editCategory(id, name);
    }

    // Delete category
    @DeleteMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Long id) {
        return categoryService.deleteCategory(id);
    }

    // View all categories
    @GetMapping("/list")
    public List<Category> listCategories() {
        return categoryService.getAllCategories();
    }

    //with list of product
    @GetMapping("/list-with-products")
    public List<Category> listCategoriesWithProducts() {
        return categoryService.getAllCategoriesWithProducts();
    }

}
