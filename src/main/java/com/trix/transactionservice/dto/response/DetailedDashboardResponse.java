package com.trix.transactionservice.dto.response;

import java.util.List;

public record DetailedDashboardResponse(
    List<DetailedPeriodResponse> periods
) {}