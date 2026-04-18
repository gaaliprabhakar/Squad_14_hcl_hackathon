package com.payment.processor.loader;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.payment.processor.entity.AccountEntity;
import com.payment.processor.repository.AccountRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class DataLoader {

    private final AccountRepository accountRepository;
    private final ObjectMapper objectMapper;

    public DataLoader(AccountRepository accountRepository,
                      ObjectMapper objectMapper) {
        this.accountRepository = accountRepository;
        this.objectMapper = objectMapper;
    }

    @PostConstruct
    public void loadAccounts() {
        try {
            // Prevent duplicate loading on restart
            if (accountRepository.count() > 0) {
                System.out.println("Accounts already loaded. Skipping...");
                return;
            }

            InputStream inputStream = getClass()
                    .getClassLoader()
                    .getResourceAsStream("data/accounts.json");

            List<AccountEntity> accounts = objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<AccountEntity>>() {
                    }
            );

            accountRepository.saveAll(accounts);

            System.out.println("Loaded " + accounts.size() + " accounts into DB");

        } catch (Exception e) {
            throw new RuntimeException(" Failed to load accounts.json", e);
        }
    }
}