package com.rubiyat.budgetBuddy.service.impl;

import com.rubiyat.budgetBuddy.common.exception.BadRequestException;
import com.rubiyat.budgetBuddy.common.exception.ResourceNotFoundException;
import com.rubiyat.budgetBuddy.dto.request.BudgetRequest;
import com.rubiyat.budgetBuddy.dto.response.BudgetResponse;
import com.rubiyat.budgetBuddy.entity.Budget;
import com.rubiyat.budgetBuddy.entity.Category;
import com.rubiyat.budgetBuddy.entity.Transaction;
import com.rubiyat.budgetBuddy.entity.User;
import com.rubiyat.budgetBuddy.entity.enums.TransactionType;
import com.rubiyat.budgetBuddy.mapper.BudgetMapper;
import com.rubiyat.budgetBuddy.repository.BudgetRepository;
import com.rubiyat.budgetBuddy.repository.TransactionRepository;
import com.rubiyat.budgetBuddy.service.BudgetService;
import com.rubiyat.budgetBuddy.service.CategoryService;
import com.rubiyat.budgetBuddy.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class BudgetServiceImpl implements BudgetService {

    private final BudgetRepository budgetRepository;
    private final CategoryService categoryService;
    private final TransactionRepository transactionRepository;
    private final UserService userService;
    private final BudgetMapper budgetMapper;

    @Override
    @Transactional
    public BudgetResponse createBudget(Long userId, BudgetRequest request) {
        validateBudgetDates(request.getStartDate(), request.getEndDate());

        User user = userService.getUserById(userId);
        Category category = resolveCategory(userId, request.getCategoryId());

        Budget budget = budgetMapper.toEntity(request);
        budget.setUser(user);
        budget.setCategory(category);

        Budget savedBudget = budgetRepository.save(budget);
        log.info("Created budget ID: {} for user: {}", savedBudget.getId(), userId);
        return populateBudgetSpending(savedBudget, userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BudgetResponse> getUserBudgets(Long userId) {
        List<Budget> budgets = budgetRepository.findByUserId(userId);
        return budgets.stream()
                .map(budget -> populateBudgetSpending(budget, userId))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public BudgetResponse getBudgetById(Long userId, Long budgetId) {
        Budget budget = findBudgetEntity(userId, budgetId);
        return populateBudgetSpending(budget, userId);
    }

    @Override
    @Transactional
    public BudgetResponse updateBudget(Long userId, Long budgetId, BudgetRequest request) {
        validateBudgetDates(request.getStartDate(), request.getEndDate());

        Budget budget = findBudgetEntity(userId, budgetId);
        Category category = resolveCategory(userId, request.getCategoryId());

        budgetMapper.updateEntityFromRequest(request, budget);
        budget.setCategory(category);

        Budget updatedBudget = budgetRepository.save(budget);
        log.info("Updated budget ID: {} for user: {}", updatedBudget.getId(), userId);
        return populateBudgetSpending(updatedBudget, userId);
    }

    @Override
    @Transactional
    public void deleteBudget(Long userId, Long budgetId) {
        Budget budget = findBudgetEntity(userId, budgetId);

        budgetRepository.delete(budget);
        log.info("Deleted budget ID: {} for user: {}", budgetId, userId);
    }

    // =========================================================================
    // Helper & Reusable Utility Methods
    // =========================================================================

    private Budget findBudgetEntity(Long userId, Long budgetId) {
        return budgetRepository.findByIdAndUserId(budgetId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Budget", "id", budgetId));
    }

    private Category resolveCategory(Long userId, Long categoryId) {
        if (categoryId == null) {
            return null;
        }
        return categoryService.getCategoryEntity(userId, categoryId);
    }

    private void validateBudgetDates(LocalDate startDate, LocalDate endDate) {
        if (endDate != null && startDate != null && endDate.isBefore(startDate)) {
            throw new BadRequestException("Budget end date cannot be before start date");
        }
    }

    private BudgetResponse populateBudgetSpending(Budget budget, Long userId) {
        BudgetResponse response = budgetMapper.toResponse(budget);

        var startInstant = budget.getStartDate().atStartOfDay().toInstant(ZoneOffset.UTC);
        var endInstant = budget.getEndDate().plusDays(1).atStartOfDay().toInstant(ZoneOffset.UTC);

        List<Transaction> transactions = transactionRepository.findByUserIdAndDateRange(userId, startInstant, endInstant);

        BigDecimal spent = transactions.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .filter(t -> budget.getCategory() == null || (t.getCategory() != null && t.getCategory().getId().equals(budget.getCategory().getId())))
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        response.setSpentAmount(spent);
        response.setRemainingAmount(budget.getAmount().subtract(spent));

        return response;
    }
}

