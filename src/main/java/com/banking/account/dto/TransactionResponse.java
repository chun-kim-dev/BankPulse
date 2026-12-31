package com.banking.account.dto;

import com.banking.TransactionType;

import java.time.LocalDateTime;

public record TransactionResponse(
        Long id,
        TransactionType type,
        double amount,
        LocalDateTime timestamp

) {
}
