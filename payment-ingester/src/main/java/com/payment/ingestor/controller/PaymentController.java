package com.payment.ingestor.controller;

import com.payment.ingestor.dto.PaymentRequest;
import com.payment.ingestor.dto.PaymentResponse;
import com.payment.ingestor.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    /**
     * POST /api/payments
     * Accepts payment request, validates, and publishes to Kafka
     */
    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(
            @Valid @RequestBody PaymentRequest request) {

        PaymentResponse response = paymentService.processPayment(request);

        return ResponseEntity.accepted().body(response); // 202 Accepted
    }
}