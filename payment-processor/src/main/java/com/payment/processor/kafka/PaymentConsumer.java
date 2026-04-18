package com.payment.processor.kafka;

import com.payment.processor.kafka.event.PaymentEvent;
import com.payment.processor.service.PaymentProcessingService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentConsumer {

    private final PaymentProcessingService processingService;

    public PaymentConsumer(PaymentProcessingService processingService) {
        this.processingService = processingService;
    }

    /**
     * Consumes messages from payments.submitted topic
     */
    @KafkaListener(
            topics = "payments.submitted",
            groupId = "payment-processor-group"
    )
    public void consume(PaymentEvent event) {

        long start = System.currentTimeMillis();

        try {
            processingService.process(event);

        } catch (Exception e) {
            // Important: log error, don't crash listener
            System.err.println("Error processing message: " + e.getMessage());
        }

        long end = System.currentTimeMillis();

        System.out.println(" Message processed in " + (end - start) + " ms");
    }
}