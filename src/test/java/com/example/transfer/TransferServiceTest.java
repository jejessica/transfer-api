package com.example.transfer;

import com.example.transfer.controller.TransferRequest;
import com.example.transfer.controller.TransferResponse;
import com.example.transfer.domain.TransferStatus;
import com.example.transfer.exception.BusinessException;
import com.example.transfer.repository.AccountRepository;
import com.example.transfer.repository.TransferRepository;
import com.example.transfer.service.TransferService;
import com.example.transfer.service.TransferProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários do TransferService com contas fictícias de demonstração.
 * Nenhuma operação financeira real é realizada.
 */
class TransferServiceTest {

    private TransferService service;

    @BeforeEach
    void setUp() {
        service = new TransferService(new TransferRepository(), new AccountRepository(), new TransferProcessor());
    }

    @Test
    void aceitaTransferenciaValidaComEstadoPending() {
        TransferRequest request = new TransferRequest("ACC-001", "ACC-002", new BigDecimal("100.00"));
        TransferResponse response = create("key-001", request);

        assertNotNull(response.id());
        assertEquals(TransferStatus.PENDING, response.status());
        assertNotNull(response.createdAt());
    }

    @Test
    void rejeitaContasIguais() {
        TransferRequest request = new TransferRequest("ACC-001", "ACC-001", new BigDecimal("50.00"));
        BusinessException ex = assertThrows(BusinessException.class,
                () -> create("key-002", request));
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, ex.getStatus());
    }

    @Test
    void rejeitaContaOrigemInexistente() {
        TransferRequest request = new TransferRequest("ACC-999", "ACC-002", new BigDecimal("50.00"));
        BusinessException ex = assertThrows(BusinessException.class,
                () -> create("key-003", request));
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, ex.getStatus());
    }

    @Test
    void rejeitaContaDestinoInexistente() {
        TransferRequest request = new TransferRequest("ACC-001", "ACC-999", new BigDecimal("50.00"));
        BusinessException ex = assertThrows(BusinessException.class,
                () -> create("key-004", request));
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, ex.getStatus());
    }

    @Test
    void idempotenciaRetornaTransferenciaExistente() {
        TransferRequest request = new TransferRequest("ACC-001", "ACC-002", new BigDecimal("50.00"));
        TransferResponse first  = create("key-idem-001", request);
        TransferResponse second = create("key-idem-001", request);

        assertEquals(first.id(), second.id());
    }

    @Test
    void idempotenciaTrataEscalasMonetariasEquivalentesComoMesmoPedido() {
        TransferRequest original = new TransferRequest("ACC-001", "ACC-002", new BigDecimal("50.0"));
        TransferRequest sameAmount = new TransferRequest("ACC-001", "ACC-002", new BigDecimal("50.00"));

        TransferResponse first = create("key-scale-001", original);
        TransferResponse replay = create("key-scale-001", sameAmount);

        assertEquals(first.id(), replay.id());
    }

    @Test
    void idempotenciaComCorpoDiferenteRetorna409() {
        TransferRequest original  = new TransferRequest("ACC-001", "ACC-002", new BigDecimal("50.00"));
        TransferRequest different = new TransferRequest("ACC-001", "ACC-002", new BigDecimal("99.00"));

        create("key-conflict-001", original);
        BusinessException ex = assertThrows(BusinessException.class,
                () -> create("key-conflict-001", different));
        assertEquals(HttpStatus.CONFLICT, ex.getStatus());
    }

    @Test
    void processamentoComSaldoSuficienteConclui() throws InterruptedException {
        TransferRequest request = new TransferRequest("ACC-001", "ACC-002", new BigDecimal("100.00"));
        TransferResponse response = create("key-proc-001", request);

        // Aguarda o processamento assíncrono terminar
        Thread.sleep(200);

        TransferResponse updated = service.find(response.id());
        assertEquals(TransferStatus.COMPLETED, updated.status());
        assertNull(updated.rejectionReason());
    }

    @Test
    void processamentoComSaldoInsuficienteRejeita() throws InterruptedException {
        // ACC-002 tem saldo de R$ 2.000,00; solicita R$ 5.000,00
        TransferRequest request = new TransferRequest("ACC-002", "ACC-001", new BigDecimal("5000.00"));
        TransferResponse response = create("key-proc-002", request);

        Thread.sleep(200);

        TransferResponse updated = service.find(response.id());
        assertEquals(TransferStatus.REJECTED, updated.status());
        assertNotNull(updated.rejectionReason());
    }

    @Test
    void consultaTransferenciaInexistenteRetorna404() {
        BusinessException ex = assertThrows(BusinessException.class,
                () -> service.find(java.util.UUID.randomUUID()));
        assertEquals(HttpStatus.NOT_FOUND, ex.getStatus());
    }

    private TransferResponse create(String key, TransferRequest request) {
        return service.create(key, request).response();
    }
}
