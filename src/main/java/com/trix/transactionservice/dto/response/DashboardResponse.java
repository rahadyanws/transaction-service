package com.trix.transactionservice.dto.response;

import java.util.List;

public record DashboardResponse(
    List<PeriodSummaryResponse> periods
) {}