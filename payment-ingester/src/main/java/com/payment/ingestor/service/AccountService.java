package com.payment.ingestor.service;

import com.payment.ingestor.dto.AccountResponse;
import com.payment.ingestor.entity.AccountEntity;
import com.payment.ingestor.exception.NotFoundException;
import com.payment.ingestor.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountResponse getAccountById(String accountId) {

        AccountEntity account = accountRepository.findById(accountId)
                .orElseThrow(() -> new NotFoundException("Account not found: " + accountId));

        return new AccountResponse(
                account.getAccountId(),
                account.getAccountName(),
                account.getAccountType(),
                account.getStatus(),
                account.getCurrency(),
                account.getOpenedDate()
        );
    }
}