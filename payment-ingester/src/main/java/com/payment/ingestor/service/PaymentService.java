package com.payment.ingestor.service;

import com.payment.ingestor.dto.PaymentRequest;
import com.payment.ingestor.dto.PaymentResponse;
import com.payment.ingestor.kafka.PaymentProducer;
import com.payment.ingestor.kafka.event.PaymentEvent;
import com.payment.ingestor.repository.AccountRepository;
import com.payment.ingestor.exception.NotFoundException;
import com.payment.ingestor.exception.ValidationException;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final AccountRepository accountRepository;
    private final PaymentProducer paymentProducer;

    public PaymentService(AccountRepository accountRepository,
                          PaymentProducer paymentProducer) {
        this.accountRepository = accountRepository;
        this.paymentProducer = paymentProducer;
    }

    public PaymentResponse processPayment(PaymentRequest request) {

        // 1. Validate accounts exist
        if (!accountRepository.existsById(request.getDebitAccountId())) {
            throw new NotFoundException("Debit account not found: " + request.getDebitAccountId());
        }

        if (!accountRepository.existsById(request.getCreditAccountId())) {
            throw new NotFoundException("Credit account not found: " + request.getCreditAccountId());
        }

        // 2. Validate same account (REJECTED case)
        if (request.getDebitAccountId().equals(request.getCreditAccountId())) {
            throw new ValidationException("Debit and credit account cannot be same");
        }

        // 3. Convert to Kafka event
        PaymentEvent event = new PaymentEvent(
                request.getPaymentId(),
                request.getDebitAccountId(),
                request.getCreditAccountId(),
                request.getAmount(),
                request.getCurrency(),
                request.getReference(),
                request.getTimestamp()
        );

        // 4. Send to Kafka (partition key = debitAccountId)
        paymentProducer.send(event.getDebitAccountId(), event);

        // 5. Return response
        return new PaymentResponse(
                request.getPaymentId(),
                "ACCEPTED",
                "Payment submitted successfully"
        );
    }
}