package com.example.transfer;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** In-memory demonstration only; data disappears when the application stops. */
@Service
public class TransferService {
    private final Map<UUID, Transfer> transfers = new ConcurrentHashMap<>();
    private final Map<String, TransferRequest> requestsByKey = new ConcurrentHashMap<>();
    private final Map<String, UUID> transferIdsByKey = new ConcurrentHashMap<>();

    public synchronized Transfer create(String idempotencyKey, TransferRequest request) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new IllegalArgumentException("Idempotency-Key is required");
        }
        UUID existingId = transferIdsByKey.get(idempotencyKey);
        if (existingId != null) {
            if (!requestsByKey.get(idempotencyKey).equals(request)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT,
                        "Idempotency-Key was already used with a different request");
            }
            return transfers.get(existingId);
        }

        Transfer transfer = Transfer.request(
                request.sourceAccountId(), request.destinationAccountId(), request.amount());
        transfers.put(transfer.id(), transfer);
        requestsByKey.put(idempotencyKey, request);
        transferIdsByKey.put(idempotencyKey, transfer.id());
        return transfer;
    }

    public Transfer find(UUID id) {
        Transfer transfer = transfers.get(id);
        if (transfer == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Transfer not found");
        }
        return transfer;
    }
}
