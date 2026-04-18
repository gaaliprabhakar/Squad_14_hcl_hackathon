package com.payment.processor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class AccountHistoryResponse {

    private String accountId;
    private List<PaymentOutcomeResponse> transactions;


}