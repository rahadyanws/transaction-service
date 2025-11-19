package com.trix.transactionservice.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record TypeSummaryResponse(
    Long count,
    BigDecimal amount
) {
  // Constructor tambahan untuk memudahkan inisialisasi 0 jika data kosong
  public static TypeSummaryResponse empty() {
    return new TypeSummaryResponse(0L, BigDecimal.ZERO);
  }
}