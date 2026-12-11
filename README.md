# API de transferência entre contas

Projeto acadêmico para explorar uma API REST de transferências fictícias usando AI-DLC e Kiro. A API movimenta apenas saldos fictícios em memória; nenhum dinheiro real é movimentado e a solução não se destina a uso bancário real.

## Executar no IntelliJ IDEA

1. Instale um JDK 17 ou superior e configure-o em **File → Project Structure → Project SDK**.
2. Abra a pasta do projeto no IntelliJ e aceite a importação do `pom.xml` como projeto Maven.
3. Execute `TransferApiApplication` pelo botão de execução ao lado de `main`, ou rode `mvn spring-boot:run` no terminal.
4. A API ficará disponível em `http://localhost:8080`.

Não é necessária extensão. O IntelliJ inclui suporte a Java e Maven; na primeira execução, Maven baixa as dependências e precisa de acesso à internet.

## Endpoints

- `POST /transfers` aceita uma transferência e retorna `202 Accepted` com estado inicial `PENDING`. Envie o cabeçalho `Idempotency-Key` e um JSON com `sourceAccountId`, `destinationAccountId` e `amount`.
- `GET /transfers/{id}` consulta uma transferência pelo UUID retornado na criação.

O processamento é assíncrono. Consulte o `GET` para ver `COMPLETED` ou `REJECTED`. As contas fictícias pré-carregadas são `ACC-001`, `ACC-002` e `ACC-003`; o valor permitido é de R$ 0,01 a R$ 10.000,00.

Exemplo de corpo:

```json
{
  "sourceAccountId": "ACC-001",
  "destinationAccountId": "ACC-002",
  "amount": 10.00
}
```

O armazenamento é temporário: os dados somem ao parar a aplicação. Consulte [CONTEXTO.md](CONTEXTO.md) e [aidlc/EXECUTION.md](aidlc/EXECUTION.md) para o estado do fluxo AI-DLC.

Exemplo de criação usando `curl`:

```bash
curl -i -X POST http://localhost:8080/transfers \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: demo-request-001" \
  -d '{"sourceAccountId":"ACC-001","destinationAccountId":"ACC-002","amount":10.00}'
```

Copie o `id` UUID da resposta para consultar a transferência com `GET /transfers/{id}`.
