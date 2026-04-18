package com.payment.processor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MetricsResponse {

    private long totalProcessed;
    private long totalHeld;
    private long totalRejected;
    private double avgProcessingTimeMs;

}