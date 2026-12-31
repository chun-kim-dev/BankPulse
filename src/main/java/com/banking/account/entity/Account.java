package com.banking.account.entity;

import com.banking.TransactionType;
import com.banking.transaction.entity.Transaction;
import jakarta.persistence.*;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "accounts")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_number", nullable = false, unique = true)
    private String accountNumber;

    @Column(name = "holder_name", nullable = false)
    private String holderName;

    @Column(nullable = false)
    private double balance;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("timestamp ASC, id ASC")
    @Getter(AccessLevel.NONE)
    private List<Transaction> transactions = new ArrayList<>();

    // Constructor for creating a new account
    public Account(String accountNumber, String holderName) {
        this(accountNumber, holderName, 0.0);
    }

    public Account(String accountNumber, String holderName, double balance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }

        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }

        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Invalid account balance.");
        }

        this.accountNumber = accountNumber.trim();
        this.holderName = holderName.trim();
        this.balance = balance;
    }

    // Deposit money
    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        double newBalance = balance + amount;
        if (!Double.isFinite(newBalance)) {
            return false;
        }

        balance = newBalance;
        addTransaction(TransactionType.DEPOSIT, amount);

        return true;
    }

    // Withdraw money
    public boolean withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;
        addTransaction(TransactionType.WITHDRAWAL, amount);

        return true;
    }

    private void addTransaction(TransactionType type, double amount) {
        Transaction transaction = new Transaction(type,amount,this);
        transactions.add(transaction);
    }

    // Return transaction history without allowing external modification
    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

}

