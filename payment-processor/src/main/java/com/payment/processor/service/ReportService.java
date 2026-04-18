package com.payment.processor.service;

import com.payment.processor.dto.*;
import com.payment.processor.entity.PaymentOutcomeEntity;
import com.payment.processor.repository.PaymentOutcomeRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final PaymentOutcomeRepository repository;

    public ReportService(PaymentOutcomeRepository repository) {
        this.repository = repository;
    }

    /**
     * GET /api/reports/summary
     */
    public SummaryResponse getSummary() {

        List<PaymentOutcomeEntity> all = repository.findAll();

        long processed = 0;
        long held = 0;
        long rejected = 0;
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (PaymentOutcomeEntity e : all) {
            switch (e.getStatus()) {
                case "PROCESSED" -> processed++;
                case "HELD" -> held++;
                case "REJECTED" -> rejected++;
            }
            totalAmount = totalAmount.add(e.getAmount());
        }

        return new SummaryResponse(processed, held, rejected, totalAmount.doubleValue());
    }

    /**
     * GET /api/reports/activity
     */
    public ActivityResponse getActivity(String status,
                                        String accountId,
                                        int page,
                                        int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("processedAt").descending());

        Page<PaymentOutcomeEntity> pageResult;

        if (status != null && accountId != null) {
            pageResult = repository
                    .findByStatusAndAccount(status, accountId, pageable);
        } else if (status != null) {
            pageResult = repository
                    .findByStatus(status, pageable);
        } else if (accountId != null) {
            pageResult = repository
                    .findByAccount(accountId, pageable);
        } else {
            pageResult = repository.findAll(pageable);
        }

        List<PaymentOutcomeResponse> content = pageResult.getContent()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return new ActivityResponse(
                content,
                page,
                size,
                pageResult.getTotalElements()
        );
    }


    // ------------------ Mapper ------------------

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