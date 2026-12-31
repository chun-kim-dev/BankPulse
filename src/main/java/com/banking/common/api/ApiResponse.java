package com.banking.common.api;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public record ApiResponse<T>(
        boolean success,
        int status,
        String message,
        T data,
        LocalDateTime timestamp
) {

    public static <T> ApiResponse<T> success(HttpStatus status, String message, T data) {
        return new ApiResponse<>(
                true,
                status.value(),
                message,
                data,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> failure(HttpStatus status, String message) {
        return new ApiResponse<>(
                false,
                status.value(),
                message,
                null,
                LocalDateTime.now()
        );
    }
}

