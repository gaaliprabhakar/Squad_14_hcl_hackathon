package com.payment.processor.service;

import com.payment.processor.entity.AccountEntity;
import com.payment.processor.entity.PaymentOutcomeEntity;
import com.payment.processor.kafka.PaymentProducer;
import com.payment.processor.kafka.event.PaymentEvent;
import com.payment.processor.kafka.event.PaymentOutcome;
import com.payment.processor.repository.AccountRepository;
import com.payment.processor.repository.PaymentOutcomeRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;

@Service
public class PaymentProcessingService {

    private final PaymentOutcomeRepository outcomeRepository;
    private final AccountRepository accountRepository;
    private final PaymentProducer paymentProducer;
    private final MetricsService metricsService;

    public PaymentProcessingService(PaymentOutcomeRepository outcomeRepository,
                                    AccountRepository accountRepository,
                                    PaymentProducer paymentProducer,
                                    MetricsService metricsService) {
        this.outcomeRepository = outcomeRepository;
        this.accountRepository = accountRepository;
        this.paymentProducer = paymentProducer;
        this.metricsService = metricsService;
    }

    public void process(PaymentEvent event) {

        long start = System.currentTimeMillis();

        // -----------------------------
        // 1. Apply business rules
        // -----------------------------
        String status;

        if (event.getDebitAccountId().equals(event.getCreditAccountId())) {
            status = "REJECTED";
        } else if (event.getAmount().compareTo(new BigDecimal("250000")) > 0) {
            status = "HELD";
        } else {
            status = "PROCESSED";
        }

        // -----------------------------
        // 2. Enrich data (account name)
        // -----------------------------
        String debitAccountName = accountRepository
                .findById(event.getDebitAccountId())
                .map(AccountEntity::getAccountName)
                .orElse("UNKNOWN");

        // -----------------------------
        // 3. Create entity
        // -----------------------------
        PaymentOutcomeEntity entity = new PaymentOutcomeEntity(null,
                event.getPaymentId(),
                event.getDebitAccountId(),
                event.getCreditAccountId(),
                event.getAmount(),
                event.getCurrency(),
                status,
                Instant.now(),
                0L, // will update later
                debitAccountName
        );

        // -----------------------------
        // 4. Save to DB (IMPORTANT: before publish)
        // -----------------------------
        outcomeRepository.save(entity);

        long end = System.currentTimeMillis();
        long processingTime = end - start;

        entity.setProcessingTimeMs(processingTime);

        // -----------------------------
        // 5. Update metrics
        // -----------------------------
        metricsService.record(status, processingTime);

        // -----------------------------
        // 6. Publish to payments.processed
        // -----------------------------
        PaymentOutcome outcome = new PaymentOutcome(
                event.getPaymentId(),
                event.getDebitAccountId(),
                event.getCreditAccountId(),
                event.getAmount(),
                event.getCurrency(),
                status,
                entity.getProcessedAt()
        );

        paymentProducer.send(event.getDebitAccountId(), outcome);
    }
}