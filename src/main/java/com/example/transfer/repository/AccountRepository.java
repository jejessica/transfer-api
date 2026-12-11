package com.example.transfer.repository;

import com.example.transfer.domain.Account;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Repositório em memória de contas fictícias de demonstração.
 * Os dados são perdidos quando a aplicação é encerrada.
 */
@Repository
public class AccountRepository {

    private final Map<String, Account> accounts = new ConcurrentHashMap<>();

    public AccountRepository() {
        accounts.put("ACC-001", new Account("ACC-001", "Alice Fictícia",  new BigDecimal("5000.00"), true));
        accounts.put("ACC-002", new Account("ACC-002", "Bruno Fictício",  new BigDecimal("2000.00"), true));
        accounts.put("ACC-003", new Account("ACC-003", "Carla Fictícia",  new BigDecimal("8500.00"), true));
    }

    public Optional<Account> findById(String id) {
        return Optional.ofNullable(accounts.get(id));
    }
}
