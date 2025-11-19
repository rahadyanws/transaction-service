package com.trix.transactionservice.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TransactionStatus {
  PENDING(0),
  APPROVE(10),
  REJECT(-1);

  private final int value;

  public static TransactionStatus fromValue(int value) {
    for (TransactionStatus status : values()) {
      if (status.value == value) {
        return status;
      }
    }
    throw new IllegalArgumentException("Unknown TransactionStatus value: " + value);
  }
}