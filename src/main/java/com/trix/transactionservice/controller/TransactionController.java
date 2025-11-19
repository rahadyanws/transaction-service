package com.trix.transactionservice.controller;

import com.trix.transactionservice.dto.request.TransactionFilterRequest;
import com.trix.transactionservice.dto.response.DashboardResponse;
import com.trix.transactionservice.dto.response.DetailedDashboardResponse;
import com.trix.transactionservice.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
@Tag(name = "Transaction API", description = "API untuk rekapitulasi transaksi")
public class TransactionController {

  private final TransactionService transactionService;

  // SOAL 1: Get Summary Default (Biasanya status Approve/10)
  @GetMapping
  @Operation(summary = "Get Dashboard Summary (Default)", description = "Mengambil rekap transaksi (default status Approve)")
  public ResponseEntity<DashboardResponse> getDashboard() {
    // Pass null agar service menggunakan default logic (Approve)
    return ResponseEntity.ok(transactionService.getTransactionSummary(null));
  }

  // SOAL 2: Post Summary dengan Filter Status
  @PostMapping
  @Operation(summary = "Get Dashboard Summary by Status", description = "Mengambil rekap transaksi berdasarkan filter status tertentu")
  public ResponseEntity<DashboardResponse> getDashboardByStatus(@RequestBody @Valid TransactionFilterRequest request) {
    return ResponseEntity.ok(transactionService.getTransactionSummary(request.status()));
  }

  @GetMapping("/dashboard")
  @Operation(summary = "Get Detailed Dashboard", description = "Mengambil dashboard lengkap dengan breakdown status (Approve, Reject, Pending)")
  public ResponseEntity<DetailedDashboardResponse> getDetailedDashboard() {
    return ResponseEntity.ok(transactionService.getDetailedDashboard());
  }
}