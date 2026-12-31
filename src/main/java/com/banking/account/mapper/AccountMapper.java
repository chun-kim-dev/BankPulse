package com.banking.account.mapper;

import com.banking.account.dto.AccountResponse;
import com.banking.account.dto.TransactionResponse;
import com.banking.account.entity.Account;
import com.banking.transaction.entity.Transaction;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {
    // Map Account entity to response DTO
    public AccountResponse toAccountResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getHolderName(),
                account.getBalance()
        );
    }

    // Map Transaction entity to response DTO
    public TransactionResponse toTransactionResponse(Transaction transaction) {

        return new TransactionResponse(
                transaction.getId(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getTimestamp()
        );
    }
}
