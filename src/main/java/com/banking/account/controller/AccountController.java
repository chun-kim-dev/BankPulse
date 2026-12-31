package com.banking.account.controller;

import com.banking.account.dto.AccountResponse;
import com.banking.account.dto.CreateAccountRequest;
import com.banking.account.dto.TransactionResponse;
import com.banking.account.entity.Account;
import com.banking.account.mapper.AccountMapper;
import com.banking.account.service.AccountService;
import com.banking.common.api.ApiResponse;
import com.banking.transaction.dto.TransactionRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;
    private final AccountMapper  accountMapper;

    // Create account
    @PostMapping
    public ResponseEntity<ApiResponse<AccountResponse>> createAccount(@RequestBody CreateAccountRequest request) {
        Account account = accountService.createAccount(request.holderName());
        AccountResponse response = accountMapper.toAccountResponse(account);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        HttpStatus.CREATED,
                        "Account created successfully.",
                        response
                ));
    }

    // Get all accounts
    @GetMapping
    public ResponseEntity<ApiResponse<List<AccountResponse>>> getAllAccounts() {
        List<AccountResponse> response = accountService
                .getAllAccounts()
                .stream()
                .map(accountMapper::toAccountResponse)
                .toList();

        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.OK,
                        "Accounts retrieved successfully.",
                        response
                )
        );

    }

    // Get account by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AccountResponse>> getAccountById(@PathVariable Long id) {
        Account account = accountService.getAccountById(id);
        AccountResponse response = accountMapper.toAccountResponse(account);

        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.OK,
                        "Account retrieved successfully.",
                        accountMapper.toAccountResponse(account)
                )
        );
    }

    // Get transaction history
    @GetMapping("/{id}/transactions")
    public ResponseEntity<ApiResponse<List<TransactionResponse>>> getTransactions(@PathVariable Long id) {
        List<TransactionResponse> response = accountService
                .getTransactions(id)
                .stream()
                .map(accountMapper::toTransactionResponse)
                .toList();

        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.OK,
                        "Transaction history retrieved successfully.",
                        response
                )
        );
    }


    // Deposit money
    @PostMapping("/{id}/deposit")
    public ResponseEntity<ApiResponse<AccountResponse>> deposit(@PathVariable Long id, @RequestBody TransactionRequest request) {
        Account account = accountService.deposit(id, request.amount());
        AccountResponse response = accountMapper.toAccountResponse(account);

        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.OK,
                        "Deposit successful.",
                        accountMapper.toAccountResponse(account)
                )
        );
    }

    // Withdraw money
    @PostMapping("/{id}/withdraw")
    public ResponseEntity<ApiResponse<AccountResponse>> withdraw(@PathVariable Long id, @RequestBody TransactionRequest request) {
        Account account = accountService.withdraw(id, request.amount());
        AccountResponse response = accountMapper.toAccountResponse(account);

        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.OK,
                        "Withdrawal successful.",
                        accountMapper.toAccountResponse(account)
                )
        );
    }

}
