package com.example.inventory.service;

import com.example.inventory.entity.Category;
import com.example.inventory.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // Add new category
    public String addCategory(String name) {
        if(categoryRepository.existsByName(name)) {
            return "Category already exists";
        }
        Category category = new Category(name);
        categoryRepository.save(category);
        return "Category added successfully";
    }

    // Edit category
    public String editCategory(Long id, String newName) {
        Optional<Category> categoryOpt = categoryRepository.findById(id);
        if(categoryOpt.isEmpty()) {
            return "Category not found";
        }
        if(categoryRepository.existsByName(newName)) {
            return "Another category with same name exists";
        }

        Category category = categoryOpt.get();
        category.setName(newName);
        categoryRepository.save(category);
        return "Category updated successfully";
    }

    // Delete category
    public String deleteCategory(Long id) {
        Optional<Category> categoryOpt = categoryRepository.findById(id);
        if(categoryOpt.isEmpty()) {
            return "Category not found";
        }

        Category category = categoryOpt.get();

        // Check if category has products
        if(category.getProducts() != null && !category.getProducts().isEmpty()) {
            return "Cannot delete category, products exist";
        }

        categoryRepository.delete(category);
        return "Category deleted successfully";
    }

    // View all categories
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Fetch categories along with products safely
    public List<Category> getAllCategoriesWithProducts() {
        return categoryRepository.findAllWithProducts();
    }


}
