package com.example.transfer.service;

import com.example.transfer.controller.TransferResponse;

/** Resultado da criação, indicando se o pedido apenas reexecutou uma chave idempotente. */
public record TransferCreationResult(TransferResponse response, boolean replayed) {
}
