# Requisitos — aprovados na Fase 1 do AI-DLC

**Status:** ✅ Aprovado
**Sessão Kiro:** `sess_cf701e99-6fef-4d74-b375-2d945147cd70`

---

## Problema e objetivo

Demonstrar uma API REST que registra transferências assíncronas entre contas bancárias fictícias, com validação de regras, movimentação de saldo em memória e consulta de estado.

## Usuários

- Cliente de demonstração que cria e consulta transferências via HTTP.
- Não há autenticação; o acesso é aberto para fins didáticos.

## Requisitos funcionais

### RF-01 — Criar transferência (`POST /transfers`)
- Aceita: conta de origem, conta de destino, valor e chave de idempotência.
- Retorna imediatamente com estado `PENDING` e um identificador único.
- Dispara processamento assíncrono simulado que atualiza o estado para `COMPLETED` ou `REJECTED`.

### RF-02 — Validações aplicadas antes de aceitar
- Valor maior ou igual a R$ 0,01.
- Valor menor ou igual a R$ 10.000,00.
- Conta de origem diferente da conta de destino.
- Conta de origem existente e ativa.
- Conta de destino existente e ativa.
- Contas existentes e ativas são validadas antes de aceitar. O saldo é verificado no processamento assíncrono; saldo insuficiente resulta em `REJECTED` consultável pelo `GET`.

### RF-03 — Idempotência
- Requisições repetidas com a mesma chave e conteúdo retornam a transferência já registrada (`200 OK`), sem criar duplicata. A mesma chave com conteúdo diferente retorna `409 Conflict`.

### RF-04 — Movimentação de saldo (simulada, em memória)
- O processamento debita o valor da conta de origem e credita na conta de destino de forma atômica.
- As contas de demonstração têm saldos iniciais fictícios pré-carregados.
- Nenhuma transação financeira real é realizada.

### RF-05 — Consultar transferência (`GET /transfers/{id}`)
- Retorna os dados da transferência pelo identificador, incluindo o estado atual.

### RF-06 — Estados da transferência
- `PENDING`: aceita, aguardando processamento.
- `COMPLETED`: processada com sucesso; saldo movimentado.
- `REJECTED`: rejeitada pelo processamento (ex.: saldo insuficiente detectado na fase assíncrona).

## Requisitos não funcionais

### RNF-01 — Consistência
- Débito e crédito ocorrem atomicamente; não pode haver débito sem crédito correspondente.

### RNF-02 — Respostas previsíveis
- Erros retornam código HTTP adequado (400, 404, 409, 422) e corpo JSON com campo `message`.

### RNF-03 — Segurança dos dados de exemplo
- Usar apenas identificadores e valores fictícios.
- Não registrar segredos, tokens ou dados pessoais em código ou logs.

## Fora do escopo nesta versão
- Autenticação e autorização.
- Persistência em banco de dados.
- Listagem de transferências.
- Limites de requisição (rate limiting).
- Observabilidade de produção.
- Reversão e reconciliação.
