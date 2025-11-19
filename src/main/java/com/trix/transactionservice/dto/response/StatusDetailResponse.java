package com.trix.transactionservice.dto.response;

import java.math.BigDecimal;

public record StatusDetailResponse(
    Long count,
    BigDecimal amount
) {
  // Helper untuk default value 0
  public static StatusDetailResponse empty() {
    return new StatusDetailResponse(0L, BigDecimal.ZERO);
  }
}