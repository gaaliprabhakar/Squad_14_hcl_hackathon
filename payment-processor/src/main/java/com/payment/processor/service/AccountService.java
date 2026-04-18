package com.payment.processor.service;

import com.payment.processor.dto.AccountHistoryResponse;
import com.payment.processor.dto.PaymentOutcomeResponse;
import com.payment.processor.entity.PaymentOutcomeEntity;
import com.payment.processor.repository.PaymentOutcomeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountService {

    private final PaymentOutcomeRepository repository;

    public AccountService(PaymentOutcomeRepository repository) {
        this.repository = repository;
    }

    public AccountHistoryResponse getAccountHistory(String accountId) {

        List<PaymentOutcomeEntity> entities =
                repository.findByDebitAccountIdOrCreditAccountIdOrderByProcessedAtDesc(
                        accountId, accountId);

        List<PaymentOutcomeResponse> responses = entities.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return new AccountHistoryResponse(accountId, responses);
    }

    private PaymentOutcomeResponse mapToResponse(PaymentOutcomeEntity entity) {
        return new PaymentOutcomeResponse(
                entity.getDebitAccountId(),
                entity.getCreditAccountId(),
                entity.getStatus(),
                entity.getAmount(),
                entity.getCurrency(),
                entity.getProcessedAt(),
                entity.getDebitAccountName()
        );
    }
}