package com.payment.ingestor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class AccountResponse {
    private String accountId;
    private String accountName;
    private String accountType;
    private String status;
    private String currency;
    private LocalDate openedDate;

}
