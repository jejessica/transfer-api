# Design — rascunho inicial

Status: proposta inicial, pendente de revisão e aprovação no fluxo AI-DLC/Kiro.

## Componentes propostos
- Controller REST para criação e consulta.
- Serviço de domínio para validações e transição de estado.
- Repositórios ilustrativos para contas e transferências.
- Persistência transacional para débito/crédito e registro da transferência.

## Decisões em aberto
- Banco de dados e estratégia de bloqueio/concorrência.
- Formato final de erros e contrato OpenAPI.
- Autenticação, autorização e limites de requisição.
- Política de reversão e reconciliação.

## Segurança
Usar IDs e valores inteiramente fictícios. Não armazenar segredos no código. Em produção, exigir controles de identidade, autorização por conta, criptografia, auditoria e revisão de segurança.

## Implementação local para demonstração
Foi adicionada uma API Spring Boot com armazenamento em memória para permitir execução e chamadas locais no IntelliJ. A implementação não movimenta saldo, não persiste dados e não oferece autenticação; serve apenas como demonstração acadêmica. Esta mudança de execução local não representa aprovação interativa do AI-DLC/Kiro.
