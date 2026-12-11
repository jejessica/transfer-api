package com.example.transfer.service;

import com.example.transfer.controller.TransferRequest;
import com.example.transfer.controller.TransferResponse;
import com.example.transfer.domain.Account;
import com.example.transfer.domain.Transfer;
import com.example.transfer.domain.TransferStatus;
import com.example.transfer.exception.BusinessException;
import com.example.transfer.repository.AccountRepository;
import com.example.transfer.repository.TransferRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Serviço de transferências fictícias de demonstração.
 * Dados em memória; nenhuma operação financeira real é realizada.
 */
@Service
public class TransferService {

    private final TransferRepository transferRepository;
    private final AccountRepository accountRepository;
    private final TransferProcessor transferProcessor;

    // Mapas para idempotência
    private final Map<String, UUID>             keyToId      = new ConcurrentHashMap<>();
    private final Map<String, TransferRequest>  keyToRequest = new ConcurrentHashMap<>();

    public TransferService(TransferRepository transferRepository,
                           AccountRepository accountRepository,
                           TransferProcessor transferProcessor) {
        this.transferRepository = transferRepository;
        this.accountRepository  = accountRepository;
        this.transferProcessor = transferProcessor;
    }

    /**
     * Cria e aceita uma transferência, retornando imediatamente com estado PENDING.
     * Validações de campo são aplicadas aqui; verificação de saldo ocorre no processamento assíncrono.
     */
    public synchronized TransferCreationResult create(String idempotencyKey, TransferRequest request) {

        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new BusinessException(HttpStatus.UNPROCESSABLE_ENTITY,
                    "O header Idempotency-Key é obrigatório.");
        }

        // --- Idempotência ---
        if (keyToId.containsKey(idempotencyKey)) {
            TransferRequest previous = keyToRequest.get(idempotencyKey);
            if (!sameRequest(previous, request)) {
                throw new BusinessException(HttpStatus.CONFLICT,
                        "O header Idempotency-Key já foi usado com um pedido diferente.");
            }
            return new TransferCreationResult(TransferResponse.from(
                    transferRepository.findById(keyToId.get(idempotencyKey)).orElseThrow()), true);
        }

        // --- Validações de campo (422) ---
        if (request.sourceAccountId().equals(request.destinationAccountId())) {
            throw new BusinessException(HttpStatus.UNPROCESSABLE_ENTITY,
                    "Conta de origem e destino devem ser diferentes.");
        }

        Account source = accountRepository.findById(request.sourceAccountId())
                .orElseThrow(() -> new BusinessException(HttpStatus.UNPROCESSABLE_ENTITY,
                        "Conta de origem não encontrada ou inativa."));
        if (!source.isActive()) {
            throw new BusinessException(HttpStatus.UNPROCESSABLE_ENTITY,
                    "Conta de origem não encontrada ou inativa.");
        }

        Account destination = accountRepository.findById(request.destinationAccountId())
                .orElseThrow(() -> new BusinessException(HttpStatus.UNPROCESSABLE_ENTITY,
                        "Conta de destino não encontrada ou inativa."));
        if (!destination.isActive()) {
            throw new BusinessException(HttpStatus.UNPROCESSABLE_ENTITY,
                    "Conta de destino não encontrada ou inativa.");
        }

        // --- Cria a transferência como PENDING ---
        Transfer transfer = new Transfer(
                UUID.randomUUID(),
                request.sourceAccountId(),
                request.destinationAccountId(),
                request.amount(),
                TransferStatus.PENDING,
                Instant.now()
        );

        transferRepository.save(transfer);
        keyToId.put(idempotencyKey, transfer.getId());
        keyToRequest.put(idempotencyKey, request);

        // Captura PENDING antes de enfileirar; a thread pode concluir imediatamente.
        TransferResponse accepted = TransferResponse.from(transfer);
        transferProcessor.process(transfer, source, destination);

        return new TransferCreationResult(accepted, false);
    }

    /** Consulta o estado atual de uma transferência. */
    public TransferResponse find(UUID id) {
        return TransferResponse.from(
                transferRepository.findById(id)
                        .orElseThrow(() -> new BusinessException(HttpStatus.NOT_FOUND,
                                "Transferência não encontrada.")));
    }

    private boolean sameRequest(TransferRequest previous, TransferRequest current) {
        return Objects.equals(previous.sourceAccountId(), current.sourceAccountId())
                && Objects.equals(previous.destinationAccountId(), current.destinationAccountId())
                && previous.amount().compareTo(current.amount()) == 0;
    }

}
