package com.trix.transactionservice.repository;

import com.trix.transactionservice.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

  // Mengambil data berdasarkan rentang waktu dan status spesifik (Soal 2)
  List<Transaction> findAllByTransactionDateBetweenAndStatus(LocalDateTime start, LocalDateTime end, Integer status);

  // Mengambil data berdasarkan rentang waktu saja (Persiapan jika status null / select all)
  List<Transaction> findAllByTransactionDateBetween(LocalDateTime start, LocalDateTime end);
}