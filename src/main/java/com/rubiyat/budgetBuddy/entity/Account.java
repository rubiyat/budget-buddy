package com.rubiyat.budgetBuddy.entity;

import com.rubiyat.budgetBuddy.common.entity.BaseAuditEntity;
import com.rubiyat.budgetBuddy.entity.enums.AccountType;
import com.rubiyat.budgetBuddy.entity.enums.TransactionType;
import jakarta.persistence.*;

import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private AccountType type;

    @Column(nullable = false, precision = 15, scale = 2)
    @Builder.Default
    private BigDecimal balance = BigDecimal.ZERO;

    @Column(nullable = false, length = 3)
    @Builder.Default
    private String currency = "USD";

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private boolean active = true;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Transaction> transactions = new ArrayList<>();

    // =========================================================================
    // Domain Methods for Business Logic Encapsulation
    // =========================================================================

    public void deposit(BigDecimal amount) {
        if (amount != null && amount.compareTo(BigDecimal.ZERO) > 0) {
            this.balance = (this.balance == null) ? amount : this.balance.add(amount);
        }
    }

    public void withdraw(BigDecimal amount) {
        if (amount != null && amount.compareTo(BigDecimal.ZERO) > 0) {
            this.balance = (this.balance == null) ? BigDecimal.ZERO.subtract(amount) : this.balance.subtract(amount);
        }
    }

    public void applyTransaction(TransactionType type, BigDecimal amount) {
        if (type == TransactionType.INCOME) {
            deposit(amount);
        } else if (type == TransactionType.EXPENSE) {
            withdraw(amount);
        }
    }

    public void revertTransaction(TransactionType type, BigDecimal amount) {
        if (type == TransactionType.INCOME) {
            withdraw(amount);
        } else if (type == TransactionType.EXPENSE) {
            deposit(amount);
        }
    }
}

