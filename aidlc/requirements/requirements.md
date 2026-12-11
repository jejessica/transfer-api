# Requisitos — rascunho inicial

Status: proposta inicial, pendente de elicitação e aprovação no fluxo AI-DLC/Kiro.

## Problema e objetivo
Demonstrar uma API REST que registra transferências entre contas fictícias com regras explícitas de validação e consulta.

## Usuários
- Cliente de demonstração que solicita e consulta transferências.
- Serviço interno fictício que aplica as regras da operação.

## Requisitos funcionais propostos
- `POST /transfers`: receber conta de origem, destino, valor e chave de idempotência.
- Validar valor maior que zero; origem e destino distintos; contas existentes e ativas; saldo disponível suficiente.
- Impedir duplicação de operação para a mesma chave de idempotência.
- Registrar estado e horário da transferência.
- `GET /transfers/{id}`: consultar transferência pelo identificador.
- Representar estados `PENDING`, `COMPLETED` e `REJECTED` no exemplo.

## Requisitos não funcionais propostos
- Operação de débito e crédito consistente e atômica.
- Não registrar credenciais ou dados de pagamento em logs.
- Erros com códigos HTTP e mensagens previsíveis.
- Documentar que autenticação, autorização, armazenamento e observabilidade de produção estão fora deste protótipo.

## Perguntas a confirmar no AI-DLC
- O processamento será síncrono ou assíncrono?
- Que política de limites e tarifas deve ser demonstrada?
- Qual retenção e conteúdo mínimo da auditoria?
- Quais cenários de concorrência e reversão entram no escopo?
