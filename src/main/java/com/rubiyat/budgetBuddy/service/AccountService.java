package com.rubiyat.budgetBuddy.service;

import com.rubiyat.budgetBuddy.dto.request.AccountRequest;
import com.rubiyat.budgetBuddy.dto.response.AccountResponse;

import java.util.List;

public interface AccountService {

    AccountResponse createAccount(Long userId, AccountRequest request);

    List<AccountResponse> getUserAccounts(Long userId);

    AccountResponse getAccountById(Long userId, Long accountId);

    AccountResponse updateAccount(Long userId, Long accountId, AccountRequest request);

    void deleteAccount(Long userId, Long accountId);

    com.rubiyat.budgetBuddy.entity.Account getAccountEntity(Long userId, Long accountId);
}

