package com.payment.processor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payment_outcomes")
@Data
@AllArgsConstructor
public class PaymentOutcomeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private UUID paymentId;

    @Column(nullable = false)
    private String debitAccountId;

    @Column(nullable = false)
    private String creditAccountId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, length = 3)
    private String currency;

    @Column(nullable = false)
    private String status; // PROCESSED, HELD, REJECTED

    @Column(nullable = false)
    private Instant processedAt;

    @Column(nullable = false)
    private long processingTimeMs;

    // Enriched field (from accounts table)
    @Column(nullable = false)
    private String debitAccountName;

    public PaymentOutcomeEntity() {

    }

    // Default constructor (required by JPA)


}