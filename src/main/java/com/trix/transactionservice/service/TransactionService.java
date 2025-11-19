package com.trix.transactionservice.service;

import com.trix.transactionservice.dto.response.DashboardResponse;
import com.trix.transactionservice.dto.response.DetailedDashboardResponse;

public interface TransactionService {
  // Parameter 'status' bisa null. Jika null, kita asumsi default (Approve) atau semua sesuai soal.
  DashboardResponse getTransactionSummary(Integer status);

  DetailedDashboardResponse getDetailedDashboard();
}