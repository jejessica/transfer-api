package com.example.transfer.repository;

import com.example.transfer.domain.Transfer;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Repositório em memória de transferências fictícias de demonstração.
 * Os dados são perdidos quando a aplicação é encerrada.
 */
@Repository
public class TransferRepository {

    private final Map<UUID, Transfer> transfers = new ConcurrentHashMap<>();

    public void save(Transfer transfer) {
        transfers.put(transfer.getId(), transfer);
    }

    public Optional<Transfer> findById(UUID id) {
        return Optional.ofNullable(transfers.get(id));
    }
}
