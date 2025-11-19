package com.trix.transactionservice.dto.response;

public record DetailedTypeResponse(
    StatusDetailResponse approve,
    StatusDetailResponse reject,
    StatusDetailResponse pending
) {}