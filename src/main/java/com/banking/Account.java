package com.banking;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Account(String accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = 0.0;
    }

    public Account(String accountNumber, String holderName, double balance) {
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Invalid account balance.");
        }

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }

    void restoreTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        double newBalance = balance + amount;

        if (!Double.isFinite(newBalance)) {
            return false;
        }

        balance = newBalance;

        Transaction transaction = new Transaction(
                TransactionType.DEPOSIT,
                amount,
                LocalDateTime.now()
        );
        // add new transaction
        transactions.add(transaction);

        return true;
    }

    public boolean withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        balance -= amount;

        Transaction transaction = new Transaction(
                TransactionType.WITHDRAWAL,
                amount,
                LocalDateTime.now()
        );

        transactions.add(transaction);
        return true;
    }

    public void printStatement(){
        System.out.println("\n========================================");
        System.out.println("ACCOUNT STATEMENT");
        System.out.println("========================================");

        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.printf("Current Balance: $%.2f%n", balance);

        System.out.println("---------------------------------------------------------------");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found for this account.");
            return;
        }

        System.out.printf("%-20s %-20s %15s%n",
                "DATE/TIME",
                "TRANSACTION TYPE",
                "AMOUNT");

        System.out.println("---------------------------------------------------------------");

        for (Transaction transaction : transactions) {
            String timestamp = transaction.getTimestamp().format(TIMESTAMP_FORMATTER);

            System.out.printf("%-20s %-20s $%14.2f%n",
                    timestamp,
                    transaction.getType(),
                    transaction.getAmount());
        }

        System.out.println("---------------------------------------------------------------");
    }
}
