package com.banking;

import com.banking.account.entity.Account;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    private final List<Account> accounts = new ArrayList<>();
    private int nextAccountNumber = 1;

    // handle to create opening account
    public Account openAccount(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Account holder name cannot be empty."
            );
        }

        String accountNumber = String.format("ACC%04d", nextAccountNumber++);

        Account account = new Account(
                accountNumber,
                name.trim()
        );
        accounts.add(account);

        return account;
    }

    // handled to find account by account number
    public Account findAccount(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) {
            return null;
        }

        for (Account account : accounts) {
            if (account.getAccountNumber().equalsIgnoreCase(accountNumber.trim())) {
                return account;
            }
        }

        return null;
    }

    public List<Account> listAccounts() {
        return new ArrayList<>(accounts);
    }

    public Bank(){}

    public Bank(List<Account> existingAccounts) {
        this.accounts.addAll(existingAccounts);

        for (Account account : existingAccounts) {
            String accountNumber = account.getAccountNumber();

            if (accountNumber.startsWith("ACC")) {
                try {
                    int number = Integer.parseInt(accountNumber.substring(3));

                    nextAccountNumber = Math.max(nextAccountNumber, number + 1);
                }
                catch (NumberFormatException ignored) {

                }
            }
        }
    }

}
