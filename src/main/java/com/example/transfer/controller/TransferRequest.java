package com.example.transfer.controller;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/** Corpo do pedido de criação de transferência. */
public record TransferRequest(
        @NotBlank(message = "sourceAccountId é obrigatório.")
        String sourceAccountId,

        @NotBlank(message = "destinationAccountId é obrigatório.")
        String destinationAccountId,

        @NotNull(message = "amount é obrigatório.")
        @DecimalMin(value = "0.01", message = "O valor mínimo é R$ 0,01.")
        @DecimalMax(value = "10000.00", message = "O valor máximo é R$ 10.000,00.")
        BigDecimal amount
) {}
