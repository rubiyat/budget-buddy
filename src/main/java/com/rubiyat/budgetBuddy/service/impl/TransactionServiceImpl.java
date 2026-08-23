package com.rubiyat.budgetBuddy.service.impl;

import com.rubiyat.budgetBuddy.common.exception.ResourceNotFoundException;
import com.rubiyat.budgetBuddy.dto.request.TransactionRequest;
import com.rubiyat.budgetBuddy.dto.response.TransactionResponse;
import com.rubiyat.budgetBuddy.entity.Account;
import com.rubiyat.budgetBuddy.entity.Category;
import com.rubiyat.budgetBuddy.entity.Transaction;
import com.rubiyat.budgetBuddy.entity.User;
import com.rubiyat.budgetBuddy.mapper.TransactionMapper;
import com.rubiyat.budgetBuddy.repository.AccountRepository;
import com.rubiyat.budgetBuddy.repository.TransactionRepository;
import com.rubiyat.budgetBuddy.service.AccountService;
import com.rubiyat.budgetBuddy.service.CategoryService;
import com.rubiyat.budgetBuddy.service.TransactionService;
import com.rubiyat.budgetBuddy.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final AccountService accountService;
    private final CategoryService categoryService;
    private final UserService userService;
    private final TransactionMapper transactionMapper;

    @Override
    @Transactional
    public TransactionResponse createTransaction(Long userId, TransactionRequest request) {
        User user = userService.getUserById(userId);
        Account account = accountService.getAccountEntity(userId, request.getAccountId());
        Category category = resolveCategory(userId, request.getCategoryId());

        Transaction transaction = transactionMapper.toEntity(request);
        transaction.setUser(user);
        transaction.setAccount(account);
        transaction.setCategory(category);

        // Encapsulated domain operation on Account
        account.applyTransaction(request.getType(), request.getAmount());
        accountRepository.save(account);

        Transaction savedTransaction = transactionRepository.save(transaction);
        log.info("Created transaction ID: {} for user: {}", savedTransaction.getId(), userId);
        return transactionMapper.toResponse(savedTransaction);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TransactionResponse> getUserTransactions(Long userId, Pageable pageable) {
        return transactionRepository.findByUserId(userId, pageable)
                .map(transactionMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionResponse getTransactionById(Long userId, Long transactionId) {
        Transaction transaction = findTransactionEntity(userId, transactionId);
        return transactionMapper.toResponse(transaction);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponse> getTransactionsByDateRange(Long userId, Instant startDate, Instant endDate) {
        List<Transaction> transactions = transactionRepository.findByUserIdAndDateRange(userId, startDate, endDate);
        return transactionMapper.toResponseList(transactions);
    }

    @Override
    @Transactional
    public TransactionResponse updateTransaction(Long userId, Long transactionId, TransactionRequest request) {
        Transaction transaction = findTransactionEntity(userId, transactionId);

        // Revert previous transaction impact on account balance
        Account currentAccount = transaction.getAccount();
        currentAccount.revertTransaction(transaction.getType(), transaction.getAmount());

        // Handle account change if user updated account ID
        Account targetAccount = currentAccount;
        if (!currentAccount.getId().equals(request.getAccountId())) {
            accountRepository.save(currentAccount);
            targetAccount = accountService.getAccountEntity(userId, request.getAccountId());
        }

        Category category = resolveCategory(userId, request.getCategoryId());

        // Apply new transaction balance impact
        targetAccount.applyTransaction(request.getType(), request.getAmount());
        accountRepository.save(targetAccount);

        transactionMapper.updateEntityFromRequest(request, transaction);
        transaction.setAccount(targetAccount);
        transaction.setCategory(category);

        Transaction updatedTransaction = transactionRepository.save(transaction);
        log.info("Updated transaction ID: {} for user: {}", updatedTransaction.getId(), userId);
        return transactionMapper.toResponse(updatedTransaction);
    }

    @Override
    @Transactional
    public void deleteTransaction(Long userId, Long transactionId) {
        Transaction transaction = findTransactionEntity(userId, transactionId);

        // Revert balance impact on account
        Account account = transaction.getAccount();
        account.revertTransaction(transaction.getType(), transaction.getAmount());
        accountRepository.save(account);

        transactionRepository.delete(transaction);
        log.info("Deleted transaction ID: {} for user: {}", transactionId, userId);
    }

    // =========================================================================
    // Helper & Reusable Utility Methods
    // =========================================================================

    private Transaction findTransactionEntity(Long userId, Long transactionId) {
        return transactionRepository.findByIdAndUserId(transactionId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction", "id", transactionId));
    }

    private Category resolveCategory(Long userId, Long categoryId) {
        if (categoryId == null) {
            return null;
        }
        return categoryService.getCategoryEntity(userId, categoryId);
    }
}

