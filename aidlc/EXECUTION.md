# Roteiro de execução e publicação

Este arquivo separa o que está preparado do que precisa ser feito no Kiro e no GitHub. Marque uma etapa como concluída somente depois de realizá-la.

## 1. Preparar o Kiro e o AI-DLC

- [ ] Localizar e seguir o anexo/guia oficial da atividade (não estava nesta pasta na verificação inicial).
- [ ] Instalar/abrir o Kiro e instalar/configurar o AI-DLC conforme esse guia.
- [ ] Abrir a pasta raiz deste projeto no Kiro.
- [ ] Executar `/aidlc` no Kiro.

## 2. Registrar o fluxo real

- [ ] Responder às perguntas apresentadas pelo AI-DLC. Copiar perguntas e respostas reais para `aidlc/requirements/questions-and-answers.md`.
- [ ] Revisar cada artefato/etapa e registrar a decisão e aprovação real em `aidlc/`.
- [ ] Guardar os artefatos gerados pelo fluxo e as instruções/configurações em `aidlc/` e `.kiro/` conforme o guia.
- [ ] Atualizar requisitos, design, código e testes de acordo com as decisões aprovadas.
- [ ] Não rotular rascunhos existentes como saída do Kiro sem que tenham sido gerados/revisados no fluxo.

## 3. Revisar o conteúdo antes de publicar

- [ ] Conferir que `README.md` explica brevemente o projeto e que `aidlc/` e `.kiro/` serão incluídos.
- [ ] Conferir que todos os exemplos são fictícios.
- [ ] Conferir que não há senhas, tokens, chaves, credenciais nem dados bancários reais.
- [ ] Revisar `git status` e a lista de arquivos a enviar.

## 4. Criar e publicar o repositório

O repositório local já foi inicializado na branch `main`, mas não tem commits nem remoto. GitHub CLI está instalado, porém a sessão `jejessica` estava com credencial inválida na última verificação.

No terminal PowerShell aberto na pasta do projeto, depois de concluir o fluxo e revisar os arquivos:

```powershell
gh auth login -h github.com -p https -w
git add -A
git commit -m "Prepare AI-DLC bank transfer API project"
gh repo create transfer-api --public --source . --remote origin --push
```

O comando de autenticação abrirá o fluxo de login no navegador; complete-o na sua conta. Se o nome `transfer-api` já estiver ocupado na conta, escolha outro nome e ajuste o comando de criação. Confirme no final qual URL pública foi criada.

## 5. Verificar acesso público

- [ ] Copiar a URL do repositório criado.
- [ ] Abrir uma janela anônima/privada, sem entrar no GitHub.
- [ ] Abrir a URL e confirmar que o repositório carrega publicamente.
- [ ] Abrir `README.md` e confirmar que as pastas `aidlc/` e `.kiro/` aparecem e seus arquivos podem ser acessados.
- [ ] Colar a URL pública na tarefa da atividade.

## Estado observado ao preparar este roteiro

Kiro não foi localizado como comando no PATH; confirme se está instalado abrindo o aplicativo. O guia citado não foi localizado nesta pasta. Nenhum passo interativo do AI-DLC, aprovação do Kiro, autenticação GitHub, criação de repositório remoto ou verificação anônima foi realizado até agora.
