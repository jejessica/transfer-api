package com.example.transfer.exception;

import org.springframework.http.HttpStatus;

/**
 * Exceção de regra de negócio com código HTTP associado.
 * Lançada pelo serviço e convertida em resposta JSON pelo ApiExceptionHandler.
 */
public class BusinessException extends RuntimeException {

    private final HttpStatus status;

    public BusinessException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() { return status; }
}
