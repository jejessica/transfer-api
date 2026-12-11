package com.example.transfer.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Representa uma transferência fictícia de demonstração.
 * Dados inteiramente simulados; nenhuma operação financeira real é realizada.
 */
public class Transfer {

    private final UUID id;
    private final String sourceAccountId;
    private final String destinationAccountId;
    private final BigDecimal amount;
    private volatile TransferStatus status;
    private volatile String rejectionReason;
    private final Instant createdAt;
    private volatile Instant updatedAt;

    public Transfer(UUID id,
                    String sourceAccountId,
                    String destinationAccountId,
                    BigDecimal amount,
                    TransferStatus status,
                    Instant createdAt) {
        this.id = id;
        this.sourceAccountId = sourceAccountId;
        this.destinationAccountId = destinationAccountId;
        this.amount = amount;
        this.status = status;
        this.rejectionReason = null;
        this.createdAt = createdAt;
        this.updatedAt = createdAt;
    }

    public UUID getId() { return id; }
    public String getSourceAccountId() { return sourceAccountId; }
    public String getDestinationAccountId() { return destinationAccountId; }
    public BigDecimal getAmount() { return amount; }
    public TransferStatus getStatus() { return status; }
    public String getRejectionReason() { return rejectionReason; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }

    /** Marca a transferência como concluída. Deve ser chamado dentro do bloco com locks adquiridos. */
    public void complete() {
        this.status = TransferStatus.COMPLETED;
        this.updatedAt = Instant.now();
    }

    /** Marca a transferência como rejeitada. Deve ser chamado dentro do bloco com locks adquiridos. */
    public void reject(String reason) {
        this.status = TransferStatus.REJECTED;
        this.rejectionReason = reason;
        this.updatedAt = Instant.now();
    }
}
