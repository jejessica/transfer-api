# Design — AI-DLC Fase 2 (revisão pós-feedback)

**Status:** ✅ Aprovado
**Sessão Kiro:** `sess_cf701e99-6fef-4d74-b375-2d945147cd70`

---

## Estrutura de pacotes

```
com.example.transfer
├── controller      TransferController
├── service         TransferService
├── domain          Transfer, Account, TransferStatus (enum)
├── repository      TransferRepository, AccountRepository (Maps em memória)
└── exception       BusinessException → ApiExceptionHandler (HTTP)
```

---

## Contrato da API

### `POST /transfers`

**Request headers**
```
Content-Type:    application/json
Idempotency-Key: <string livre, obrigatória>
```

**Request body**
```json
{
  "sourceAccountId":      "ACC-001",
  "destinationAccountId": "ACC-002",
  "amount":               150.00
}
```

**Resposta de sucesso — `202 Accepted`**
```
Location: /transfers/TRF-abc123
```
```json
{
  "id":        "TRF-abc123",
  "status":    "PENDING",
  "createdAt": "<timestamp ISO-8601 gerado no momento da chamada>"
}
```

**Idempotência**
| Situação | Comportamento |
|---|---|
| Mesma `Idempotency-Key` + mesmo corpo | `200 OK`; retorna a transferência existente (mesmos `id` e `status` atuais), sem criar duplicata. |
| Mesma `Idempotency-Key` + corpo diferente | `409 Conflict` com `message` explicativo. |

**Erros de validação — `422 Unprocessable Entity`** (detectados antes de aceitar)
| Regra violada | `message` |
|---|---|
| `amount` < 0,01 ou > 10.000,00 | "O valor deve estar entre R$ 0,01 e R$ 10.000,00." |
| `sourceAccountId` == `destinationAccountId` | "Conta de origem e destino devem ser diferentes." |
| Conta de origem não encontrada ou inativa | "Conta de origem não encontrada ou inativa." |
| Conta de destino não encontrada ou inativa | "Conta de destino não encontrada ou inativa." |
| `Idempotency-Key` ausente | "O header Idempotency-Key é obrigatório." |

> **Nota:** saldo insuficiente **não** é validado antes de aceitar. A verificação ocorre no processamento assíncrono e resulta em estado `REJECTED` consultável via `GET`.

---

### `GET /transfers/{id}`

**Resposta de sucesso — `200 OK`**
```json
{
  "id":                   "TRF-abc123",
  "sourceAccountId":      "ACC-001",
  "destinationAccountId": "ACC-002",
  "amount":               150.00,
  "status":               "COMPLETED",
  "rejectionReason":      null,
  "createdAt":            "<timestamp ISO-8601>",
  "updatedAt":            "<timestamp ISO-8601>"
}
```

Quando `status` é `REJECTED`, o campo `rejectionReason` contém o motivo (ex.: `"Saldo insuficiente na conta de origem."`).

**Erro — `404 Not Found`**
```json
{ "message": "Transferência não encontrada." }
```

---

## Estados e transições

```
PENDING ──► COMPLETED   (saldo disponível; débito e crédito realizados)
PENDING ──► REJECTED    (saldo insuficiente no momento do processamento)
```

Não há transições a partir de `COMPLETED` ou `REJECTED`.

---

## Processamento assíncrono

- O Spring Boot executa o processamento via `@Async` em um `ThreadPoolTaskExecutor` declarado explicitamente na configuração.
- `@EnableAsync` ativado em classe de configuração dedicada (`AsyncConfig`).
- Fluxo do processamento:
  1. Localiza conta de origem e verifica saldo disponível.
  2. Se saldo insuficiente: marca transferência como `REJECTED` com motivo; devolve o saldo inalterado.
  3. Se saldo suficiente: debita a origem, credita o destino e marca `COMPLETED`.
- Não há delay artificial. O processamento ocorre assim que a thread do pool estiver disponível.

---

## Atomicidade e concorrência

- `AccountRepository` mantém um `Map<String, Account>` protegido por `ReentrantLock` por conta (um lock por `accountId`).
- O processamento adquire os locks das duas contas em ordem lexicográfica do `accountId` para evitar deadlock.
- Sob os locks das duas contas, as três operações — verificação de saldo, débito/crédito e atualização do estado da transferência — ocorrem como uma única operação atômica. Nenhuma delas é realizada fora do bloco bloqueado.

## Precisão numérica

- Todos os valores monetários são representados como `BigDecimal`.
- O valor mínimo aceito é `new BigDecimal("0.01")` e o máximo é `new BigDecimal("10000.00")`.
- Comparações de valor usam `compareTo`, nunca `equals` nem aritmética de ponto flutuante.
- Os saldos iniciais das contas fictícias são definidos como `BigDecimal` com escala explícita.

---

## Contas pré-carregadas em memória

| ID | Titular | Saldo inicial | Ativa |
|---|---|---|---|
| ACC-001 | Alice Fictícia | `new BigDecimal("5000.00")` | Sim |
| ACC-002 | Bruno Fictício | `new BigDecimal("2000.00")` | Sim |
| ACC-003 | Carla Fictícia | `new BigDecimal("8500.00")` | Sim |

Dados inteiramente fictícios; nenhum valor real é movimentado.

---

## Tratamento de erros

Todos os erros seguem o envelope:
```json
{ "message": "<descrição legível>" }
```

| Situação | HTTP |
|---|---|
| Campo inválido no pedido | 422 |
| Idempotência com corpo divergente | 409 |
| Transferência não encontrada | 404 |
| `REJECTED` por saldo insuficiente | consultável via GET; não gera erro HTTP no POST |

---

## Fora do escopo nesta versão

- Autenticação e autorização.
- Persistência em banco de dados.
- Listagem de transferências.
- Rate limiting.
- Observabilidade de produção.
- Reversão e reconciliação.
