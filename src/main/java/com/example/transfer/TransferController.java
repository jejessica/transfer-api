package com.example.transfer;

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

    @PostMapping
    public ResponseEntity<Transfer> create(
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @Valid @RequestBody TransferRequest request) {
        Transfer transfer = transferService.create(idempotencyKey, request);
        return ResponseEntity.created(URI.create("/transfers/" + transfer.id()))
                .body(transfer);
    }

    @GetMapping("/{id}")
    public Transfer find(@PathVariable UUID id) {
        return transferService.find(id);
    }
}
