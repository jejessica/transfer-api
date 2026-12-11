package com.example.transfer.domain;

import java.math.BigDecimal;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Conta bancária fictícia de demonstração.
 * Dados inteiramente simulados; nenhuma operação financeira real é realizada.
 */
public class Account {

    private final String id;
    private final String holderName;
    private BigDecimal balance;
    private final boolean active;
    private final ReentrantLock lock = new ReentrantLock();

    public Account(String id, String holderName, BigDecimal balance, boolean active) {
        this.id = id;
        this.holderName = holderName;
        this.balance = balance;
        this.active = active;
    }

    public String getId() { return id; }
    public String getHolderName() { return holderName; }
    public BigDecimal getBalance() { return balance; }
    public boolean isActive() { return active; }
    public ReentrantLock getLock() { return lock; }

    /** Debita o valor. Deve ser chamado somente dentro do bloco com lock adquirido. */
    public void debit(BigDecimal amount) {
        this.balance = this.balance.subtract(amount);
    }

    /** Credita o valor. Deve ser chamado somente dentro do bloco com lock adquirido. */
    public void credit(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }
}
