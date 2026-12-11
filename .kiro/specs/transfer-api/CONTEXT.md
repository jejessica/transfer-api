# Transfer API — contexto aprovado

Projeto acadêmico de API REST para transferências entre contas fictícias. O fluxo AI-DLC no Kiro registrou e aprovou Requirements e Design; a Implementation foi gerada e revisada, com aprovação final da usuária ainda pendente.

## Regras acordadas

- `POST /transfers` cria uma solicitação assíncrona (`202 Accepted`, estado inicial `PENDING`); `GET /transfers/{id}` consulta o estado.
- Valores entre R$ 0,01 e R$ 10.000,00, modelados em `BigDecimal`.
- Contas fictícias pré-carregadas `ACC-001`, `ACC-002` e `ACC-003`; sem autenticação nesta versão.
- Saldo é conferido durante o processamento assíncrono. Se suficiente, débito/crédito ocorrem sob locks ordenados; se insuficiente, a transferência termina `REJECTED` com motivo.
- `Idempotency-Key` repete a operação existente para o mesmo pedido; a mesma chave com conteúdo diferente retorna `409 Conflict`.

## Limites

Armazenamento em memória, sem persistência nem liquidação real. Usar somente dados fictícios. Não adicionar segredos, chaves ou credenciais ao repositório.
