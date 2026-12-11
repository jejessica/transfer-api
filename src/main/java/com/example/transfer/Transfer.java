package com.example.transfer;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/** Educational model only. This class does not perform a real bank transfer. */
public record Transfer(
        UUID id,
        String sourceAccountId,
        String destinationAccountId,
        BigDecimal amount,
        Status status,
        Instant createdAt) {

    public enum Status { PENDING, COMPLETED, REJECTED }

    public static Transfer request(String source, String destination, BigDecimal amount) {
        if (source == null || source.isBlank() || destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Account identifiers are required");
        }
        if (source.equals(destination)) {
            throw new IllegalArgumentException("Source and destination must differ");
        }
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        return new Transfer(UUID.randomUUID(), source, destination, amount,
                Status.PENDING, Instant.now());
    }
}
