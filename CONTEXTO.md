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

- Há um repositório Git local recém-inicializado, ainda sem commits.
- Não há remoto GitHub configurado.
- GitHub CLI está instalado, mas a autenticação local está inválida e precisa ser refeita.
- O comando `kiro` não foi encontrado no PATH durante a verificação inicial. Isso não prova que o aplicativo não esteja instalado; confirme abrindo o Kiro no computador.
- Os arquivos existentes em `aidlc/`, `.kiro/` e `src/` são material de preparação/rascunho. Nenhuma execução interativa do `/aidlc` ou aprovação de etapa foi confirmada até este registro.

## Próxima ação

Consulte `aidlc/EXECUTION.md` para o roteiro de conclusão. Atualize este contexto após executar o Kiro e depois de publicar e verificar o repositório.
