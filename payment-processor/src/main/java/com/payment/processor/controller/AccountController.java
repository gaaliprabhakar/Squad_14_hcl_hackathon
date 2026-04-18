package com.payment.processor.controller;

import com.payment.processor.dto.AccountHistoryResponse;
import com.payment.processor.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    /**
     * GET /api/accounts/{accountId}/history
     */
    @GetMapping("/{accountId}/history")
    public AccountHistoryResponse getAccountHistory(@PathVariable String accountId) {
        return accountService.getAccountHistory(accountId);
    }
}