# AI-DLC — Fase 3: Implementation

**Status:** ✅ Aprovado
**Sessão Kiro:** `sess_cf701e99-6fef-4d74-b375-2d945147cd70`
**Resultado dos testes:** 19 executados, 0 falhas, 0 erros — BUILD SUCCESS

---

## Arquivos produzidos

### Produção (`src/main/java/com/example/transfer/`)

| Arquivo | Responsabilidade |
|---|---|
| `TransferApiApplication.java` | Ponto de entrada Spring Boot |
| `config/AsyncConfig.java` | `@EnableAsync` + `ThreadPoolTaskExecutor` explícito (`transfer-async-`) |
| `domain/TransferStatus.java` | Enum `PENDING`, `COMPLETED`, `REJECTED` |
| `domain/Account.java` | Conta fictícia com `ReentrantLock` por instância, `debit` e `credit` |
| `domain/Transfer.java` | Entidade de transferência com `complete()` e `reject(reason)` |
| `repository/AccountRepository.java` | Map em memória; carrega ACC-001, ACC-002, ACC-003 fictícias |
| `repository/TransferRepository.java` | Map em memória por UUID |
| `service/TransferProcessor.java` | `@Async("transferExecutor")` — adquire locks em ordem lexicográfica, verifica saldo, debita/credita e atualiza estado atomicamente |
| `service/TransferService.java` | Validações de campo (422), idempotência, criação PENDING, disparo do processor |
| `service/TransferCreationResult.java` | Record com `response` e flag `replayed` para o controller distinguir 202 de 200 |
| `controller/TransferRequest.java` | Record com `@NotBlank`, `@DecimalMin("0.01")`, `@DecimalMax("10000.00")` |
| `controller/TransferResponse.java` | Record de saída com `rejectionReason` nullable |
| `controller/TransferController.java` | `POST /transfers` → 202 + `Location`; replay → 200; `GET /transfers/{id}` → 200/404 |
| `exception/BusinessException.java` | RuntimeException com `HttpStatus` associado |
| `exception/ApiExceptionHandler.java` | Converte `BusinessException`, `MethodArgumentNotValidException` e `MissingRequestHeaderException` em JSON `{"message":"..."}` |

### Testes (`src/test/java/com/example/transfer/`)

| Arquivo | Cobertura |
|---|---|
| `TransferControllerTest.java` | 9 testes de integração: 202+Location, 422 (sem header, valor abaixo, acima, contas iguais, conta inexistente), idempotência replay, 409 conflito, 404 |
| `TransferServiceTest.java` | 10 testes unitários: pedido válido, contas iguais, conta origem/destino inexistente, idempotência, escala monetária equivalente, 409, processamento COMPLETED, processamento REJECTED, 404 |

---

## Decisões de implementação notáveis

- `@Async` colocado em `TransferProcessor` (bean separado) para garantir que a chamada passe pelo proxy do Spring — um método `@Async` chamado de dentro da própria classe não é interceptado.
- Comparação de `amount` para idempotência usa `compareTo`, não `equals`, para tratar `50.0` e `50.00` como equivalentes.
- `volatile` nos campos mutáveis de `Transfer` (`status`, `rejectionReason`, `updatedAt`) garante visibilidade entre threads sem bloquear leituras do `GET`.
- Locks adquiridos em ordem lexicográfica do `accountId` em `TransferProcessor` previne deadlock em transferências concorrentes entre as mesmas contas em sentidos opostos.
