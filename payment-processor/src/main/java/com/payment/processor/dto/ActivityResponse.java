package com.payment.processor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ActivityResponse {

    private List<PaymentOutcomeResponse> content;
    private int page;
    private int size;
    private long totalElements;

    // constructor + getters
}