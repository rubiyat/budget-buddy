package com.rubiyat.budgetBuddy.service;

import com.rubiyat.budgetBuddy.dto.request.BudgetRequest;
import com.rubiyat.budgetBuddy.dto.response.BudgetResponse;

import java.util.List;

public interface BudgetService {

    BudgetResponse createBudget(Long userId, BudgetRequest request);

    List<BudgetResponse> getUserBudgets(Long userId);

    BudgetResponse getBudgetById(Long userId, Long budgetId);

    BudgetResponse updateBudget(Long userId, Long budgetId, BudgetRequest request);

    void deleteBudget(Long userId, Long budgetId);
}
