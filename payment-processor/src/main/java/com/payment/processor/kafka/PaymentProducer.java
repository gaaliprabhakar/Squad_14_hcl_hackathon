package com.payment.processor.kafka;

import com.payment.processor.kafka.event.PaymentEvent;
import com.payment.processor.kafka.event.PaymentOutcome;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PaymentProducer {

    private static final String TOPIC = "payments.processed";

    private final KafkaTemplate<String, PaymentOutcome> kafkaTemplate;

    public PaymentProducer(KafkaTemplate<String, PaymentOutcome> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Send payment event to Kafka
     *
     * @param key   -> partition key (debitAccountId)
     * @param event -> payment event payload
     */
    public void send(String key, PaymentOutcome event) {

        kafkaTemplate.send(TOPIC, key, event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        // Log failure
                        System.err.println(" Failed to send message: " + ex.getMessage());
                    } else {
                        // Log success (use logger in real code)
                        System.out.println(" Message sent to topic " + TOPIC +
                                " partition=" + result.getRecordMetadata().partition() +
                                " offset=" + result.getRecordMetadata().offset());
                    }
                });
    }
}