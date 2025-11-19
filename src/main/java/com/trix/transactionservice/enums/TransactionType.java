package com.trix.transactionservice.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TransactionType {
  DEPOSIT(1),
  WITHDRAW(2);

  private final int value;

  // Helper method (Opsional, berguna jika validasi input)
  public static TransactionType fromValue(int value) {
    for (TransactionType type : values()) {
      if (type.value == value) {
        return type;
      }
    }
    throw new IllegalArgumentException("Unknown TransactionType value: " + value);
  }
}