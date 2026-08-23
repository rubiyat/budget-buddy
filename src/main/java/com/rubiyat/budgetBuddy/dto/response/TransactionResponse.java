package com.rubiyat.budgetBuddy.dto.response;

import com.rubiyat.budgetBuddy.entity.enums.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {

    private Long id;
    private Long userId;
    private Long accountId;
    private String accountName;
    private Long categoryId;
    private String categoryName;
    private BigDecimal amount;
    private TransactionType type;
    private Instant transactionDate;
    private String description;
    private String notes;
    private Instant createdAt;
    private Instant updatedAt;
}
