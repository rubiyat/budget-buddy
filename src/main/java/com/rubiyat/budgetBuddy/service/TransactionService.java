package com.rubiyat.budgetBuddy.service;

import com.rubiyat.budgetBuddy.dto.request.TransactionRequest;
import com.rubiyat.budgetBuddy.dto.response.TransactionResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.Instant;
import java.util.List;

public interface TransactionService {

    TransactionResponse createTransaction(Long userId, TransactionRequest request);

    Page<TransactionResponse> getUserTransactions(Long userId, Pageable pageable);

    TransactionResponse getTransactionById(Long userId, Long transactionId);

    List<TransactionResponse> getTransactionsByDateRange(Long userId, Instant startDate, Instant endDate);

    TransactionResponse updateTransaction(Long userId, Long transactionId, TransactionRequest request);

    void deleteTransaction(Long userId, Long transactionId);
}
