package com.payment.processor.repository;

import com.payment.processor.entity.PaymentOutcomeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PaymentOutcomeRepository extends JpaRepository<PaymentOutcomeEntity, Long> {

    // Idempotency check
    boolean existsByPaymentId(UUID paymentId);

    // Account history (latest first)
    List<PaymentOutcomeEntity>
    findByDebitAccountIdOrCreditAccountIdOrderByProcessedAtDesc(
            String debitAccountId,
            String creditAccountId
    );

    // Pagination by status
    Page<PaymentOutcomeEntity> findByStatus(String status, Pageable pageable);

    // Pagination by account
    @Query("""
        SELECT p FROM PaymentOutcomeEntity p
        WHERE p.debitAccountId = :accountId OR p.creditAccountId = :accountId
    """)
    Page<PaymentOutcomeEntity> findByAccount(String accountId, Pageable pageable);

    // Pagination by status + account
    @Query("""
        SELECT p FROM PaymentOutcomeEntity p
        WHERE p.status = :status
        AND (p.debitAccountId = :accountId OR p.creditAccountId = :accountId)
    """)
    Page<PaymentOutcomeEntity> findByStatusAndAccount(
            String status,
            String accountId,
            Pageable pageable
    );
}