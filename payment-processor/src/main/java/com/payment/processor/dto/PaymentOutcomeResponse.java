package com.payment.processor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@AllArgsConstructor
public class PaymentOutcomeResponse {

    private String debitAccountId;
    private String creditAccountId;
    private String status;
    private BigDecimal amount;
    private String currency;
    private Instant processedAt;
    private String debitAccountName; // enriched

    // constructor + getters
}