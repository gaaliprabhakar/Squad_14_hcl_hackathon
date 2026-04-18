package com.payment.ingestor.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "accounts")
@Data
@AllArgsConstructor
public class AccountEntity {
    public AccountEntity() {
    }

    @Id
    @Column(name = "account_id", nullable = false, unique = true)
    private String accountId;

    @Column(name = "account_name", nullable = false)
    private String accountName;

    @Column(name = "account_type", nullable = false)
    private String accountType; // PERSONAL, BUSINESS, SAVINGS

    @Column(name = "status", nullable = false)
    private String status; // ACTIVE, SUSPENDED

    @Column(name = "currency", nullable = false, length = 3)
    private String currency; // GBP, EUR, USD

    @Column(name = "opened_date", nullable = false)
    private LocalDate openedDate;
}
