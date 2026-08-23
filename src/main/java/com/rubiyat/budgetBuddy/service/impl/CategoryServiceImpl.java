package com.rubiyat.budgetBuddy.service.impl;

import com.rubiyat.budgetBuddy.common.exception.BadRequestException;
import com.rubiyat.budgetBuddy.common.exception.ResourceNotFoundException;
import com.rubiyat.budgetBuddy.dto.request.CategoryRequest;
import com.rubiyat.budgetBuddy.dto.response.CategoryResponse;
import com.rubiyat.budgetBuddy.entity.Category;
import com.rubiyat.budgetBuddy.entity.User;
import com.rubiyat.budgetBuddy.entity.enums.CategoryType;
import com.rubiyat.budgetBuddy.mapper.CategoryMapper;
import com.rubiyat.budgetBuddy.repository.CategoryRepository;
import com.rubiyat.budgetBuddy.service.CategoryService;
import com.rubiyat.budgetBuddy.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserService userService;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional
    public CategoryResponse createCategory(Long userId, CategoryRequest request) {
        User user = userService.getUserById(userId);
        Category category = categoryMapper.toEntity(request);
        category.setUser(user);
        category.setDefault(false);

        Category savedCategory = categoryRepository.save(category);
        log.info("Created category with ID: {} for user: {}", savedCategory.getId(), userId);
        return categoryMapper.toResponse(savedCategory);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getAvailableCategories(Long userId) {
        List<Category> categories = categoryRepository.findAllAvailableForUser(userId);
        return categoryMapper.toResponseList(categories);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getAvailableCategoriesByType(Long userId, CategoryType type) {
        List<Category> categories = categoryRepository.findAvailableForUserByType(userId, type);
        return categoryMapper.toResponseList(categories);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getCategoryById(Long userId, Long categoryId) {
        Category category = getCategoryEntity(userId, categoryId);
        return categoryMapper.toResponse(category);
    }

    @Override
    @Transactional
    public CategoryResponse updateCategory(Long userId, Long categoryId, CategoryRequest request) {
        Category category = categoryRepository.findByIdAndUserId(categoryId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Custom Category", "id", categoryId));

        if (category.isDefault()) {
            throw new BadRequestException("Default system categories cannot be modified");
        }

        categoryMapper.updateEntityFromRequest(request, category);
        Category updatedCategory = categoryRepository.save(category);
        log.info("Updated category with ID: {} for user: {}", updatedCategory.getId(), userId);
        return categoryMapper.toResponse(updatedCategory);
    }

    @Override
    @Transactional
    public void deleteCategory(Long userId, Long categoryId) {
        Category category = categoryRepository.findByIdAndUserId(categoryId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Custom Category", "id", categoryId));

        if (category.isDefault()) {
            throw new BadRequestException("Default system categories cannot be deleted");
        }

        categoryRepository.delete(category);
        log.info("Deleted category with ID: {} for user: {}", categoryId, userId);
    }

    @Override
    @Transactional(readOnly = true)
    public Category getCategoryEntity(Long userId, Long categoryId) {
        return categoryRepository.findById(categoryId)
                .filter(c -> c.isDefault() || (c.getUser() != null && c.getUser().getId().equals(userId)))
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", categoryId));
    }
}

