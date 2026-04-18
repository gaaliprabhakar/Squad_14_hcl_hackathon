package com.payment.processor.service;

import com.payment.processor.dto.MetricsResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;

@Service
public class MetricsService {

    private final AtomicLong totalProcessed = new AtomicLong();
    private final AtomicLong totalHeld = new AtomicLong();
    private final AtomicLong totalRejected = new AtomicLong();
    private final AtomicLong totalProcessingTime = new AtomicLong();
    private final AtomicLong totalCount = new AtomicLong();

    public void record(String status, long processingTimeMs) {

        switch (status) {
            case "PROCESSED" -> totalProcessed.incrementAndGet();
            case "HELD" -> totalHeld.incrementAndGet();
            case "REJECTED" -> totalRejected.incrementAndGet();
        }

        totalProcessingTime.addAndGet(processingTimeMs);
        totalCount.incrementAndGet();
    }

    public MetricsResponse getMetrics() {

        double avgTime = totalCount.get() == 0
                ? 0
                : (double) totalProcessingTime.get() / totalCount.get();

        return new MetricsResponse(
                totalProcessed.get(),
                totalHeld.get(),
                totalRejected.get(),
                avgTime
        );
    }
}