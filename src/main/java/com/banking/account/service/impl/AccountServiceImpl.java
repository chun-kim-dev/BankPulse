package com.banking.account.service.impl;

import com.banking.account.entity.Account;
import com.banking.account.repository.AccountRepository;
import com.banking.account.service.AccountService;
import com.banking.transaction.entity.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    @Transactional
    public Account createAccount(String holderName) {
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }

        // Generate account number
        long nextAccountNumber = accountRepository.count() + 1;
        String accountNumber = String.format("ACC%04d", nextAccountNumber);

        Account account = new Account(accountNumber,holderName);

        return accountRepository.save(account);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Account getAccountById(Long id) {
        return findAccountOrThrow(id);
    }

    @Override
    @Transactional
    public Account deposit(Long id, double amount) {
        Account account = findAccountOrThrow(id);

        if (!account.deposit(amount)) {
            throw new IllegalArgumentException("deposit amount cannot be negative.");
        }

        return accountRepository.save(account);
    }

    @Override
    @Transactional
    public Account withdraw(Long id, double amount) {
        Account account = findAccountOrThrow(id);

        if (!account.withdraw(amount)) {
            throw new IllegalArgumentException("Invalid withdrawal amount or insufficient balance.");
        }

        return accountRepository.save(account);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Transaction> getTransactions(Long accountId) {
        Account account = findAccountOrThrow(accountId);

        return new ArrayList<>(account.getTransactions());
    }

    private Account findAccountOrThrow(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Account not found with ID: " + id));
    }
}
