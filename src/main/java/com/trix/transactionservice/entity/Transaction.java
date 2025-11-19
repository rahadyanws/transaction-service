package com.trix.transactionservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transaction") // Pastikan nama tabel sesuai (lowercase) karena beberapa DB case-sensitive
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY) // Asumsi auto-increment/serial sequence
  private Long id;

  @Column(name = "user_id")
  private Long userId;

  @Column(name = "transaction_type")
  private Integer transactionType; // Value: 1 (Deposit), 2 (Withdraw)

  @Column(name = "transaction_date")
  private LocalDateTime transactionDate; // Maps to DATETIME(6)

  @Column(name = "amount", precision = 66, scale = 6) // Mapping presisi DECIMAL(66,6)
  private BigDecimal amount;

  @Column(name = "status")
  private Integer status; // Value: 0 (Pending), 10 (Approve), -1 (Reject)
}