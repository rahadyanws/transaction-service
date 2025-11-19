package com.trix.transactionservice.dto.request;

import jakarta.validation.constraints.NotNull;

// Menggunakan Record untuk Request Body sangat efisien di Spring Boot 3
public record TransactionFilterRequest(
    @NotNull(message = "Status cannot be null")
    Integer status
) {}