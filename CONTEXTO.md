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

## Escopo ilustrativo

O rascunho descreve criação e consulta de transferências, validação de valor positivo, origem diferente do destino, disponibilidade das contas e saldo, idempotência, consistência transacional e trilha de auditoria. Esses pontos ainda devem ser confirmados pelo fluxo AI-DLC.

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
- O Kiro não foi encontrado no PATH, menu Iniciar, diretórios usuais de instalação nem registro de aplicativos deste ambiente.
- O guia/anexo citado na atividade não foi encontrado nas pastas do projeto ou nos documentos usuais pesquisados.
- Nenhuma execução interativa de `/aidlc`, resposta a perguntas reais ou aprovação de etapa foi confirmada. Os arquivos em `aidlc/` e `.kiro/` continuam sendo preparação/rascunhos e instruções para o fluxo.
- A última consulta local indicou sessão GitHub CLI inválida e falha de resolução de `github.com`; portanto, novas atualizações não podem ser enviadas por esta sessão até a conectividade/autenticação voltar.
- A conferência em janela anônima sem login e a colagem da URL na tarefa ainda não foram confirmadas.

## Próxima ação

Consulte `aidlc/EXECUTION.md`. Para completar fielmente a atividade, é necessário disponibilizar o Kiro e o guia, executar o fluxo e registrar os artefatos reais; depois, enviar as atualizações ao GitHub, conferir em janela anônima e colar a URL na tarefa.
