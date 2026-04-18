package com.payment.ingestor.controller;

import com.payment.ingestor.dto.AccountResponse;
import com.payment.ingestor.service.AccountService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accountService;

    // Constructor Injection (best practice)
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    /**
     * GET /api/accounts/{accountId}
     * Returns account details
     */
    @GetMapping("/{accountId}")
    public ResponseEntity<AccountResponse> getAccount(
            @PathVariable @NotBlank String accountId) {

        AccountResponse response = accountService.getAccountById(accountId);

        return ResponseEntity.ok(response);
    }
}
