package com.payment.processor.kafka.event;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
public class PaymentOutcome {

    private UUID paymentId;
    private String debitAccountId;
    private String creditAccountId;
    private BigDecimal amount;
    private String currency;
    private String status; // PROCESSED, HELD, REJECTED
    private Instant processedAt;

    // Default constructor (required for deserialization)
    public PaymentOutcome() {
    }

}