package com.banking.transaction;

import com.banking.TransactionType;

import java.time.LocalDateTime;

public class Transactions {
    private final TransactionType type;
    private final double amount;
    private final LocalDateTime timestamp;

    public Transactions(TransactionType type, double amount, LocalDateTime timestamp) {
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
