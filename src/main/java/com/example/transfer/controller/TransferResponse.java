package com.example.transfer.controller;

import com.example.transfer.domain.Transfer;
import com.example.transfer.domain.TransferStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/** Representação JSON de uma transferência retornada pela API. */
public record TransferResponse(
        UUID id,
        String sourceAccountId,
        String destinationAccountId,
        BigDecimal amount,
        TransferStatus status,
        String rejectionReason,
        Instant createdAt,
        Instant updatedAt
) {
    public static TransferResponse from(Transfer t) {
        return new TransferResponse(
                t.getId(),
                t.getSourceAccountId(),
                t.getDestinationAccountId(),
                t.getAmount(),
                t.getStatus(),
                t.getRejectionReason(),
                t.getCreatedAt(),
                t.getUpdatedAt()
        );
    }
}
