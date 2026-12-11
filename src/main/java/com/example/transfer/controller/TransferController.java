package com.example.transfer.controller;

import com.example.transfer.service.TransferService;
import com.example.transfer.service.TransferCreationResult;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    /**
     * Aceita uma solicitação de transferência e retorna 202 com estado PENDING.
     * O processamento ocorre assincronamente; consulte o estado via GET /transfers/{id}.
     */
    @PostMapping
    public ResponseEntity<TransferResponse> create(
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @Valid @RequestBody TransferRequest request) {

        TransferCreationResult result = transferService.create(idempotencyKey, request);
        TransferResponse response = result.response();
        if (result.replayed()) {
            return ResponseEntity.ok(response);
        }
        URI location = URI.create("/transfers/" + response.id());
        return ResponseEntity.accepted()
                .location(location)
                .body(response);
    }

    /** Consulta o estado atual de uma transferência pelo identificador. */
    @GetMapping("/{id}")
    public TransferResponse find(@PathVariable UUID id) {
        return transferService.find(id);
    }
}
