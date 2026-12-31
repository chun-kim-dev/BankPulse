package com.banking.account.service;

import com.banking.account.entity.Account;
import com.banking.transaction.entity.Transaction;

import java.util.List;

public interface AccountService {
    Account createAccount(String holderName);

    List<Account> getAllAccounts();

    Account getAccountById(Long id);

    Account deposit(Long id, double amount);

    Account withdraw(Long id, double amount);

    List<Transaction> getTransactions(Long accountId);
}
