package com.trix.transactionservice.dto.response;

public record DetailedPeriodResponse(
    String name,
    DetailedTypeResponse deposit,
    DetailedTypeResponse withdraw
) {}