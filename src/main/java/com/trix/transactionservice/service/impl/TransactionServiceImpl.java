package com.trix.transactionservice.service.impl;

import com.trix.transactionservice.dto.response.*;
import com.trix.transactionservice.enums.TransactionStatus;
import com.trix.transactionservice.entity.Transaction;
import com.trix.transactionservice.enums.TransactionType;
import com.trix.transactionservice.repository.TransactionRepository;
import com.trix.transactionservice.service.TransactionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

  private final TransactionRepository repository;

 // Konstanta ID Status & Tipe sesuai PDF
  private static final int STATUS_APPROVE = 10;
  private static final int TYPE_DEPOSIT = 1;
  private static final int TYPE_WITHDRAW = 2;

  @Override
  public DashboardResponse getTransactionSummary(Integer status) {
    // Jika status tidak dikirim (null), default soal 1 adalah "Approve"
    // Jika status dikirim (soal 2), gunakan status tersebut.
    Integer filterStatus = (status == null) ? STATUS_APPROVE : status;

    log.info("Generating dashboard summary with filter status: {}", filterStatus);

    List<PeriodSummaryResponse> periods = new ArrayList<>();
    LocalDateTime now = LocalDateTime.now();

    // 1. TODAY
    LocalDateTime startToday = now.toLocalDate().atStartOfDay();
    periods.add(calculatePeriod("today", startToday, now, filterStatus));

    // 2. YESTERDAY
    // Full day dari 00:00 s/d 23:59:59 kemarin
    LocalDateTime startYesterday = now.minusDays(1).toLocalDate().atStartOfDay();
    LocalDateTime endYesterday = now.minusDays(1).toLocalDate().atTime(LocalTime.MAX);
    periods.add(calculatePeriod("yesterday", startYesterday, endYesterday, filterStatus));

    // 3. THIS WEEK
    // Mulai dari Senin minggu ini jam 00:00 sampai sekarang
    LocalDateTime startThisWeek = now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
        .toLocalDate().atStartOfDay();
    periods.add(calculatePeriod("thisWeek", startThisWeek, now, filterStatus));

    // 4. LAST WEEK
    // Mulai dari Senin minggu lalu s/d Minggu minggu lalu 23:59
    LocalDateTime startLastWeek = startThisWeek.minusWeeks(1);
    LocalDateTime endLastWeek = startThisWeek.minusSeconds(1); // 1 detik sebelum This Week mulai
    periods.add(calculatePeriod("lastWeek", startLastWeek, endLastWeek, filterStatus));

    return new DashboardResponse(periods);
  }

  // Helper method untuk mengambil data & menghitung summary
  private PeriodSummaryResponse calculatePeriod(String periodName, LocalDateTime start, LocalDateTime end, Integer status) {
    // Fetch Data
    List<Transaction> transactions = repository.findAllByTransactionDateBetweenAndStatus(start, end, status);

    // Calculate Deposit
    TypeSummaryResponse depositSummary = calculateTypeSummary(transactions, TYPE_DEPOSIT);

    // Calculate Withdraw
    TypeSummaryResponse withdrawSummary = calculateTypeSummary(transactions, TYPE_WITHDRAW);

    return new PeriodSummaryResponse(periodName, depositSummary, withdrawSummary);
  }

  // Helper method menggunakan Java Stream untuk Sum & Count
  private TypeSummaryResponse calculateTypeSummary(List<Transaction> transactions, int typeId) {
    var filtered = transactions.stream()
        .filter(t -> t.getTransactionType() == typeId)
        .toList();

    long count = filtered.size();

    // Menggunakan reduce untuk menjumlahkan BigDecimal
    BigDecimal totalAmount = filtered.stream()
        .map(Transaction::getAmount)
        .reduce(BigDecimal.ZERO, BigDecimal::add);

    return new TypeSummaryResponse(count, totalAmount);
  }

  @Override
  public DetailedDashboardResponse getDetailedDashboard() {
    log.info("Generating detailed dashboard breakdown...");

    List<DetailedPeriodResponse> periods = new ArrayList<>();
    LocalDateTime now = LocalDateTime.now();

    // Jika Anda pakai hack tanggal untuk testing, ganti 'now' di sini juga.
    // LocalDateTime now = LocalDateTime.of(2025, 12, 1, 23, 59, 59);

    // 1. TODAY
    LocalDateTime startToday = now.toLocalDate().atStartOfDay();
    periods.add(calculateDetailedPeriod("today", startToday, now));

    // 2. YESTERDAY
    LocalDateTime startYesterday = now.minusDays(1).toLocalDate().atStartOfDay();
    LocalDateTime endYesterday = now.minusDays(1).toLocalDate().atTime(LocalTime.MAX);
    periods.add(calculateDetailedPeriod("yesterday", startYesterday, endYesterday));

    // 3. THIS WEEK
    LocalDateTime startThisWeek = now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
        .toLocalDate().atStartOfDay();
    periods.add(calculateDetailedPeriod("thisWeek", startThisWeek, now));

    // 4. LAST WEEK
    LocalDateTime startLastWeek = startThisWeek.minusWeeks(1);
    LocalDateTime endLastWeek = startThisWeek.minusSeconds(1);
    periods.add(calculateDetailedPeriod("lastWeek", startLastWeek, endLastWeek));

    return new DetailedDashboardResponse(periods);
  }

  // Helper method khusus Soal 3
  private DetailedPeriodResponse calculateDetailedPeriod(String name, LocalDateTime start, LocalDateTime end) {
    // 1. Ambil SEMUA data di range tanggal ini (tanpa filter status)
    List<Transaction> transactions = repository.findAllByTransactionDateBetween(start, end);

    // 2. Hitung Detail untuk Deposit
    DetailedTypeResponse depositDetail = calculateDetailedType(transactions, TYPE_DEPOSIT);

    // 3. Hitung Detail untuk Withdraw
    DetailedTypeResponse withdrawDetail = calculateDetailedType(transactions, TYPE_WITHDRAW);

    return new DetailedPeriodResponse(name, depositDetail, withdrawDetail);
  }

  private DetailedTypeResponse calculateDetailedType(List<Transaction> transactions, int type) {
    // Filter dulu berdasarkan Type (Deposit/Withdraw)
    List<Transaction> byType = transactions.stream()
        .filter(t -> t.getTransactionType() == type)
        .toList();

    // Mapping ke status masing-masing
    return new DetailedTypeResponse(
        calculateStatusDetail(byType, TransactionStatus.APPROVE.getValue()), // 10
        calculateStatusDetail(byType, TransactionStatus.REJECT.getValue()),  // -1
        calculateStatusDetail(byType, TransactionStatus.PENDING.getValue())  // 0
    );
  }

  private StatusDetailResponse calculateStatusDetail(List<Transaction> transactions, int status) {
    var filtered = transactions.stream()
        .filter(t -> t.getStatus() == status)
        .toList();

    if (filtered.isEmpty()) {
      return StatusDetailResponse.empty();
    }

    long count = filtered.size();
    BigDecimal amount = filtered.stream()
        .map(Transaction::getAmount)
        .reduce(BigDecimal.ZERO, BigDecimal::add);

    return new StatusDetailResponse(count, amount);
  }
}