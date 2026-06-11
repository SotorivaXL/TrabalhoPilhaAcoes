# TrabalhoPilha

Projeto Java simples para demonstrar o uso da estrutura de dados **pilha** em um sistema de controle de acoes.

## Objetivo

O programa permite:

- registrar uma acao;
- desfazer a ultima acao registrada;
- listar as acoes disponiveis para desfazer.

A pilha possui capacidade fixa de **5 acoes**, definida na classe `Main`.

## Estrutura

- `src/Main.java`: menu principal e interacao com o usuario.
- `src/PilhaAcoes.java`: implementacao da pilha de acoes.
- `src/Acao.java`: classe que representa uma acao.

## Como executar

No terminal, dentro da pasta do projeto, compile os arquivos:

```powershell
javac src\*.java
```

Depois, execute o programa:

```powershell
java -cp src Main
```

## Exemplo de uso

Ao iniciar, o sistema exibe um menu com as opcoes:

1. Inserir uma acao
2. Desfazer a ultima acao
3. Listar acoes disponiveis para desfazer
4. Sair
