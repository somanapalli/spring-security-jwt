package com.example.service;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.dto.CategoryDTO;
import com.example.entity.Category;
import com.example.entity.Product;
import com.example.exception.CategoryNotFoundException;
import com.example.mapper.CategoryMapper;
import com.example.mapper.ProductMapper;
import com.example.repository.CategoryRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final ProductMapper productMapper;

    // Create category with products
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category = categoryMapper.toEntity(categoryDTO);

        // Link products to category
        if (category.getProducts() != null) {
            category.getProducts().forEach(p -> p.setCategory(category));
        }

        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toDto(savedCategory);
    }

    // Get all categories (with products)
    public List<CategoryDTO> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toDto)
                .collect(Collectors.toList());
    }

    // Get category by ID
    public CategoryDTO getCategoryById(Long id) throws Exception {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + id));
        return categoryMapper.toDto(category);
    }

    // Update category and its products
    public CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO) throws Exception {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new Exception("Category not found with id: " + id));

        existingCategory.setCategoryName(categoryDTO.getCategoryName());

        // Handle products
        existingCategory.getProducts().clear(); // remove old products
        if (categoryDTO.getProducts() != null) {
            List<Product> products = categoryDTO.getProducts().stream()
                    .map(productMapper::toEntity)
                    .peek(p -> p.setCategory(existingCategory))
                    .collect(Collectors.toList());
            existingCategory.getProducts().addAll(products);
        }

        Category updatedCategory = categoryRepository.save(existingCategory);
        return categoryMapper.toDto(updatedCategory);
    }

    // Delete category (and cascade delete products)
    public void deleteCategory(Long id) throws Exception {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new Exception("Category not found with id: " + id));
        categoryRepository.delete(category);
    }
}
