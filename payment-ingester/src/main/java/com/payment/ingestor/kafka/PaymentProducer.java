package com.payment.ingestor.kafka;

import com.payment.ingestor.kafka.event.PaymentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PaymentProducer {

    private static final String TOPIC = "payments.submitted";

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public PaymentProducer(KafkaTemplate<String, PaymentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Send payment event to Kafka
     *
     * @param key   -> partition key (debitAccountId)
     * @param event -> payment event payload
     */
    public void send(String key, PaymentEvent event) {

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