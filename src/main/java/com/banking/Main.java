package com.banking;

import java.util.Scanner;

public class Main {

    private final Scanner scanner = new Scanner(System.in);
    private final Bank bank = new Bank();

    public static void main(String[] args) {
        new Main().run();
    }

    private void displayMenu() {
        System.out.println("================================");
        System.out.println("     BANK ACCOUNT MANAGEMENT");
        System.out.println("================================");
        System.out.println("1) Open Account");
        System.out.println("2) Deposit");
        System.out.println("3) Withdraw");
        System.out.println("4) List Accounts");
        System.out.println("5) Exit");
        System.out.println("================================");

    }

    private void run() {
        boolean running = true;

        while (running) {
            displayMenu();// display menu option

            System.out.print("Choose an option to perform operation: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> openAccount();
                case "2" -> deposit();
                case "3" -> withdraw();
                case "4" -> listAccounts();
                case "5" -> {
                    System.out.println("Thank you for using Bank Console!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please choose between 1 and 5.");
            }

            System.out.println();
        }

        scanner.close();
    }


    private void openAccount() {
        System.out.println("\n--- OPEN NEW ACCOUNT ---");
        System.out.print("Enter account holder name: ");
        String holderName = scanner.nextLine();

        try {
            Account account = bank.openAccount(holderName);
            System.out.println("Account created successfully!");
            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Holder Name: " + account.getHolderName());
            System.out.printf("Initial Balance: $%.2f%n", account.getBalance());

        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());

        }
    }

    private void deposit() {
        System.out.println("\n--- DEPOSIT MONEY ---");
        Account account = findAccountFromInput();
        if (account == null) {
            return;
        }

        Double amount = readAmount();
        if (amount == null) {
            return;
        }

        if (account.deposit(amount)) {
            System.out.println("Deposit successful!");
            System.out.printf("New Balance: $%.2f%n", account.getBalance());

        } else {
            System.out.println("Deposit rejected. Amount must be positive and valid.");
        }
    }

    private void withdraw() {
        System.out.println("\n--- WITHDRAW MONEY ---");
        Account account = findAccountFromInput();

        if (account == null) {
            return;
        }

        Double amount = readAmount();
        if (amount == null) {
            return;
        }

        if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful!");
            System.out.printf("Remaining Balance: $%.2f%n", account.getBalance());

        } else if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Withdrawal rejected. Amount must be positive and valid.");

        } else {
            System.out.println("Withdrawal rejected. Insufficient balance.");
        }
    }

    private void listAccounts() {
        System.out.println("\n--- ACCOUNT LIST ---");
        var accounts = bank.listAccounts();
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        System.out.printf("%-15s %-25s %15s%n",
                "ACCOUNT NUMBER",
                "HOLDER NAME",
                "BALANCE");
        System.out.println("--------------------------------------------------------");

        for (Account account : accounts) {
            System.out.printf("%-15s %-25s $%14.2f%n",
                    account.getAccountNumber(),
                    account.getHolderName(),
                    account.getBalance());
        }
    }

    private Account findAccountFromInput() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();
        Account account = bank.findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found.");

        }

        return account;
    }

    private Double readAmount() {
        System.out.print("Enter amount: ");
        String input = scanner.nextLine().trim();

        try {
            return Double.parseDouble(input);

        } catch (NumberFormatException ex) {
            System.out.println("Invalid amount. Please enter a numeric value.");
            return null;
        }
    }
}

