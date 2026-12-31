package com.banking.transaction.entity;

import com.banking.TransactionType;
import com.banking.account.entity.Account;
import jakarta.persistence.*;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", nullable = false, length = 20)
    private TransactionType type;

    @Column(nullable = false)
    private double amount;

    @Column(name = "transaction_datetime", nullable = false)
    private LocalDateTime timestamp;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    public Transaction(TransactionType type, double amount, Account account) {
        if (type == null) {
            throw new IllegalArgumentException("Transaction type cannot be null.");
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive and valid.");
        }

        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }

        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.account = account;
    }
}