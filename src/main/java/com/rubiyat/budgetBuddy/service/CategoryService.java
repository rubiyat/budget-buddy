package com.rubiyat.budgetBuddy.service;

import com.rubiyat.budgetBuddy.dto.request.CategoryRequest;
import com.rubiyat.budgetBuddy.dto.response.CategoryResponse;
import com.rubiyat.budgetBuddy.entity.enums.CategoryType;

import java.util.List;

public interface CategoryService {

    CategoryResponse createCategory(Long userId, CategoryRequest request);

    List<CategoryResponse> getAvailableCategories(Long userId);

    List<CategoryResponse> getAvailableCategoriesByType(Long userId, CategoryType type);

    CategoryResponse getCategoryById(Long userId, Long categoryId);

    CategoryResponse updateCategory(Long userId, Long categoryId, CategoryRequest request);

    void deleteCategory(Long userId, Long categoryId);

    com.rubiyat.budgetBuddy.entity.Category getCategoryEntity(Long userId, Long categoryId);
}

