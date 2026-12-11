# Contexto do projeto — API de transferência com AI-DLC e Kiro

## Objetivo

Preparar um projeto acadêmico que demonstre uma API REST de transferência entre contas bancárias fictícias e documentar o fluxo de desenvolvimento AI-DLC solicitado na atividade.

## Entrega solicitada

- Repositório público no GitHub com o projeto inteiro.
- Código e testes produzidos durante a atividade.
- Pastas `aidlc/` e `.kiro/`, incluindo perguntas, respostas e artefatos do fluxo.
- Um `README.md` curto em português.
- Conferência de acesso ao repositório e aos arquivos em uma janela anônima.

## Segurança e escopo

- Usar apenas nomes, identificadores, contas e valores fictícios.
- Não publicar senhas, tokens, chaves, credenciais ou dados bancários reais.
- Este é um exercício acadêmico, não um sistema bancário pronto para produção.
- O código não precisa estar funcional e os testes não precisam passar, conforme o enunciado.
- O diretório `sources/`, caso esteja presente no projeto pai com materiais de referência, é somente para leitura. Não altere arquivos nele.
- O anexo mencionado no enunciado não foi localizado nesta pasta. Se ele estiver em outro lugar, usar suas instruções como referência antes de executar o fluxo.

## Escopo aprovado no AI-DLC

API fictícia com criação assíncrona e consulta de transferências, limites de R$ 0,01 a R$ 10.000,00, contas de demonstração pré-carregadas, idempotência e débito/crédito atômicos em memória. As respostas e aprovações de Requirements e Design estão registradas em `aidlc/`; detalhes de implementação e testes estão em `aidlc/implementation/implementation.md`.

## Fluxo de trabalho da atividade

1. Instalar e abrir o Kiro.
2. Instalar/configurar o AI-DLC conforme o material da atividade.
3. Abrir este projeto no Kiro e executar `/aidlc`.
4. Responder às perguntas do fluxo; registrar as respostas em `aidlc/requirements/questions-and-answers.md`.
5. Revisar e aprovar cada etapa no Kiro; guardar os artefatos produzidos em `aidlc/` e os arquivos de configuração/instrução em `.kiro/`.
6. Atualizar o README e revisar que só há dados fictícios e nenhum segredo.
7. Inicializar/usar Git, criar um repositório público no GitHub e enviar o projeto.
8. Abrir a URL em janela anônima, sem sessão autenticada, e confirmar que `README.md`, `aidlc/` e `.kiro/` estão visíveis.
9. Colar a URL pública na tarefa da atividade.

## Estado deste diretório

- O projeto está no repositório público `https://github.com/jejessica/transfer-api`, na branch `main`; o commit da API local foi enviado, conforme confirmação do GitHub pelo usuário.
- A API Spring Boot local foi executada no IntelliJ e uma criação de transferência fictícia foi confirmada com resposta `PENDING`. O armazenamento é em memória e os dados desaparecem quando o processo para.
- O Kiro IDE foi instalado e aberto com a pasta `transfer-api`.
- A conversa do AI-DLC no Kiro registrou Requirements e Design aprovados. A Implementation foi gerada e depois revisada para corrigir conflitos Spring e a chamada assíncrona.
- A suíte Maven foi executada: 19 testes, sem falhas ou erros. A aprovação final da Implementation pela usuária no Kiro ainda precisa ser registrada.
- O guia/anexo citado no enunciado não foi encontrado nos documentos pesquisados.
- O repositório público existe em `https://github.com/jejessica/transfer-api`. As alterações atuais de Implementation e os registros atualizados ainda precisam ser commitados/enviados.
- A conferência em janela anônima sem login e a colagem da URL na tarefa ainda não foram confirmadas.

## Próxima ação

Consulte `aidlc/EXECUTION.md`. Registre a aprovação final da Implementation no Kiro, envie as atualizações ao GitHub, confira em janela anônima e cole a URL na tarefa da atividade.
