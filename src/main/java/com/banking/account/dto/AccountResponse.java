package com.banking.account.dto;

public record AccountResponse(
        Long id,
        String accountNumber,
        String holderName,
        double balance
) {
}
