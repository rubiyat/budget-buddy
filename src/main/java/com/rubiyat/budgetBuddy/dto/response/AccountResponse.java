package com.rubiyat.budgetBuddy.dto.response;

import com.rubiyat.budgetBuddy.entity.enums.AccountType;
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
public class AccountResponse {

    private Long id;
    private Long userId;
    private String name;
    private AccountType type;
    private BigDecimal balance;
    private String currency;
    private boolean active;
    private Instant createdAt;
    private Instant updatedAt;
}
