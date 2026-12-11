# Perguntas e respostas — AI-DLC Fase 1 (Requirements)

Registro da elicitação interativa realizada no Kiro. Respostas fornecidas pela usuária e aprovadas nesta sessão.

| # | Pergunta | Resposta aprovada |
|---|---|---|
| R1 | O processamento será síncrono ou assíncrono? | Assíncrono: `POST /transfers` retorna `PENDING`; processamento simulado atualiza o estado para `COMPLETED` ou `REJECTED` depois. |
| R2 | Valor mínimo e máximo por transferência? | Mínimo R$ 0,01 e máximo R$ 10.000,00. |
| R3 | A API precisa de autenticação? | Não. Exercício acadêmico com dados fictícios; autenticação fora do escopo. |
| R4 | O saldo deve ser movimentado em memória? | Sim. Débito e crédito atômicos em contas fictícias com saldos iniciais pré-carregados. Nenhuma transação real. |
| R5 | É necessário listar transferências? | Não. Apenas `POST /transfers` e `GET /transfers/{id}` nesta versão. |

## Aprovação da Fase 1
- **Data:** sessão Kiro `sess_cf701e99-6fef-4d74-b375-2d945147cd70`
- **Aprovado por:** usuária (respostas fornecidas acima)
- **Status:** ✅ Aprovado — avançar para Design
