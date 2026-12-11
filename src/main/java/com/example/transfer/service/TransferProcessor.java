package com.example.transfer.service;

import com.example.transfer.domain.Account;
import com.example.transfer.domain.Transfer;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/** Processador separado para que a chamada passe pelo proxy do Spring @Async. */
@Service
public class TransferProcessor {

    @Async("transferExecutor")
    public void process(Transfer transfer, Account source, Account destination) {
        Account first = source.getId().compareTo(destination.getId()) <= 0 ? source : destination;
        Account second = first == source ? destination : source;

        first.getLock().lock();
        try {
            second.getLock().lock();
            try {
                BigDecimal balance = source.getBalance();
                if (balance.compareTo(transfer.getAmount()) < 0) {
                    transfer.reject("Saldo insuficiente na conta de origem.");
                } else {
                    source.debit(transfer.getAmount());
                    destination.credit(transfer.getAmount());
                    transfer.complete();
                }
            } finally {
                second.getLock().unlock();
            }
        } finally {
            first.getLock().unlock();
        }
    }
}
