package com.trix.transactionservice.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record PeriodSummaryResponse(
    String name,

    @JsonProperty("deposit")
    TypeSummaryResponse deposit,

    @JsonProperty("withdraw")
    TypeSummaryResponse withdraw
) {}