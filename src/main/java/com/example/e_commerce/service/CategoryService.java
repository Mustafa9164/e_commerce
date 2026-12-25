package com.example.e_commerce.service;

import com.example.e_commerce.dtos.CreateCategoryRequestDto;
import com.example.e_commerce.exceptions.ResourceNotFoundException;
import com.example.e_commerce.repository.CategoryRepository;
import com.example.e_commerce.schema.Category;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }

    public Category createCategory(CreateCategoryRequestDto createCategoryRequestDto) {

        Category category = Category.builder()
                .name(createCategoryRequestDto.getName())
                .build();

        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        categoryRepository.delete(category);
        log.info("Category with id {} deleted successfully", id);
    }
}
