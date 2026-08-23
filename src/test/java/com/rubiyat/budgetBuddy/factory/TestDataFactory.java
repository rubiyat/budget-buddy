package com.rubiyat.budgetBuddy.factory;

import com.rubiyat.budgetBuddy.dto.request.*;
import com.rubiyat.budgetBuddy.dto.response.*;
import com.rubiyat.budgetBuddy.entity.enums.AccountType;
import com.rubiyat.budgetBuddy.entity.enums.BudgetPeriod;
import com.rubiyat.budgetBuddy.entity.enums.CategoryType;
import com.rubiyat.budgetBuddy.entity.enums.Role;
import com.rubiyat.budgetBuddy.entity.enums.TransactionType;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

public class TestDataFactory {

    public static UserResponse createUserResponse(Long id, String email) {
        return UserResponse.builder()
                .id(id)
                .email(email)
                .firstName("John")
                .lastName("Doe")
                .role(Role.ROLE_USER)
                .active(true)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }

    public static AccountRequest createAccountRequest(String name, AccountType type, BigDecimal balance) {
        return AccountRequest.builder()
                .name(name)
                .type(type)
                .balance(balance)
                .currency("USD")
                .build();
    }

    public static AccountResponse createAccountResponse(Long id, String name, AccountType type, BigDecimal balance) {
        return AccountResponse.builder()
                .id(id)
                .name(name)
                .type(type)
                .balance(balance)
                .currency("USD")
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }

    public static CategoryRequest createCategoryRequest(String name, CategoryType type) {
        return CategoryRequest.builder()
                .name(name)
                .type(type)
                .icon("icon-tag")
                .color("#3357FF")
                .build();
    }

    public static CategoryResponse createCategoryResponse(Long id, String name, CategoryType type, boolean isDefault) {
        return CategoryResponse.builder()
                .id(id)
                .name(name)
                .type(type)
                .icon("icon-tag")
                .color("#3357FF")
                .isDefault(isDefault)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }

    public static BudgetRequest createBudgetRequest(Long categoryId, BigDecimal amount) {
        return BudgetRequest.builder()
                .categoryId(categoryId)
                .amount(amount)
                .period(BudgetPeriod.MONTHLY)
                .startDate(LocalDate.of(2026, 8, 1))
                .endDate(LocalDate.of(2026, 8, 31))
                .build();
    }

    public static BudgetResponse createBudgetResponse(Long id, Long categoryId, String categoryName, BigDecimal amount, BigDecimal spent) {
        return BudgetResponse.builder()
                .id(id)
                .categoryId(categoryId)
                .categoryName(categoryName)
                .amount(amount)
                .spentAmount(spent)
                .remainingAmount(amount.subtract(spent))
                .period(BudgetPeriod.MONTHLY)
                .startDate(LocalDate.of(2026, 8, 1))
                .endDate(LocalDate.of(2026, 8, 31))
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }

    public static TransactionRequest createTransactionRequest(Long accountId, Long categoryId, BigDecimal amount, TransactionType type, String description) {
        return TransactionRequest.builder()
                .accountId(accountId)
                .categoryId(categoryId)
                .amount(amount)
                .type(type)
                .transactionDate(Instant.parse("2026-08-23T12:00:00Z"))
                .description(description)
                .notes("Test note")
                .build();
    }

    public static TransactionResponse createTransactionResponse(Long id, Long accountId, Long categoryId, BigDecimal amount, TransactionType type, String description) {
        return TransactionResponse.builder()
                .id(id)
                .accountId(accountId)
                .accountName("Checking Account")
                .categoryId(categoryId)
                .categoryName("Groceries")
                .amount(amount)
                .type(type)
                .transactionDate(Instant.parse("2026-08-23T12:00:00Z"))
                .description(description)
                .notes("Test note")
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }
}
