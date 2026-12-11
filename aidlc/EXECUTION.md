# Roteiro de execução e publicação

Este registro distingue atividades confirmadas de itens pendentes. Não marque a execução ou aprovação do AI-DLC sem evidência do fluxo real no Kiro.

## AI-DLC e Kiro

- [ ] Obter e seguir o guia/anexo oficial da atividade (não foi localizado nos documentos pesquisados).
- [ ] Instalar/abrir o Kiro e configurar AI-DLC conforme o guia (Kiro não foi encontrado neste ambiente).
- [ ] Abrir a raiz do projeto no Kiro e executar `/aidlc`.
- [ ] Registrar as perguntas e respostas reais em `aidlc/requirements/questions-and-answers.md`.
- [ ] Revisar e aprovar cada fase no Kiro; guardar os artefatos reais em `aidlc/` e as configurações/instruções em `.kiro/`.
- [ ] Atualizar o projeto de acordo com as decisões aprovadas.

Até que esses itens sejam feitos, `aidlc/` e `.kiro/` contêm somente contexto, rascunhos e instruções de preparação.

## Projeto local

- [x] README curto descreve a API e como executá-la no IntelliJ.
- [x] Código e testes de exemplo estão no projeto.
- [x] Exemplos usam identificadores e valores fictícios.
- [x] A API Spring Boot local foi iniciada no IntelliJ e o usuário confirmou uma criação `POST /transfers` com status `PENDING`.
- [ ] Testes automatizados executados e verificados.

A API de demonstração usa armazenamento em memória, não movimenta saldo e perde os dados quando é encerrada.

## GitHub e entrega

- [x] Repositório público criado: <https://github.com/jejessica/transfer-api>.
- [x] Commit `Add local Spring Boot transfer API` enviado à branch `main`, confirmado pelo usuário após `git push` retornar `Everything up-to-date`.
- [ ] Conferir o repositório em janela anônima, sem sessão do GitHub, incluindo `README.md`, `aidlc/` e `.kiro/`.
- [ ] Colar a URL pública na tarefa da atividade.

Na última verificação deste ambiente, GitHub CLI indicou autenticação inválida e a conexão não resolveu `github.com`. Depois de concluir o fluxo Kiro e revisar os arquivos, restabeleça a sessão/conexão e envie quaisquer novos commits com `git push origin main`.
