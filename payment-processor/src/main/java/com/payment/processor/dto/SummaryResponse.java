package com.payment.processor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SummaryResponse {

    private long totalProcessed;
    private long totalHeld;
    private long totalRejected;
    private double totalAmount;
}