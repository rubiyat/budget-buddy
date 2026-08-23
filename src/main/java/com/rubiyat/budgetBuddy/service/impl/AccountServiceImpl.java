package com.rubiyat.budgetBuddy.service.impl;

import com.rubiyat.budgetBuddy.common.exception.ResourceNotFoundException;
import com.rubiyat.budgetBuddy.dto.request.AccountRequest;
import com.rubiyat.budgetBuddy.dto.response.AccountResponse;
import com.rubiyat.budgetBuddy.entity.Account;
import com.rubiyat.budgetBuddy.entity.User;
import com.rubiyat.budgetBuddy.mapper.AccountMapper;
import com.rubiyat.budgetBuddy.repository.AccountRepository;
import com.rubiyat.budgetBuddy.service.AccountService;
import com.rubiyat.budgetBuddy.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final UserService userService;
    private final AccountMapper accountMapper;

    @Override
    @Transactional
    public AccountResponse createAccount(Long userId, AccountRequest request) {
        User user = userService.getUserById(userId);
        Account account = accountMapper.toEntity(request);
        account.setUser(user);

        Account savedAccount = accountRepository.save(account);
        log.info("Created account with ID: {} for user: {}", savedAccount.getId(), userId);
        return accountMapper.toResponse(savedAccount);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountResponse> getUserAccounts(Long userId) {
        List<Account> accounts = accountRepository.findByUserId(userId);
        return accountMapper.toResponseList(accounts);
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponse getAccountById(Long userId, Long accountId) {
        Account account = getAccountEntity(userId, accountId);
        return accountMapper.toResponse(account);
    }

    @Override
    @Transactional
    public AccountResponse updateAccount(Long userId, Long accountId, AccountRequest request) {
        Account account = getAccountEntity(userId, accountId);

        accountMapper.updateEntityFromRequest(request, account);
        Account updatedAccount = accountRepository.save(account);
        log.info("Updated account with ID: {} for user: {}", updatedAccount.getId(), userId);
        return accountMapper.toResponse(updatedAccount);
    }

    @Override
    @Transactional
    public void deleteAccount(Long userId, Long accountId) {
        Account account = getAccountEntity(userId, accountId);

        accountRepository.delete(account);
        log.info("Deleted account with ID: {} for user: {}", accountId, userId);
    }

    @Override
    @Transactional(readOnly = true)
    public Account getAccountEntity(Long userId, Long accountId) {
        return accountRepository.findByIdAndUserId(accountId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Account", "id", accountId));
    }
}

