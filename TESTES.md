# Relatório de testes

Testes feitos em 07/12/2026, com Java 21 (Eclipse Temurin 21.0.13) no Windows 11.
O programa foi compilado a partir dos arquivos do repositório e testado na própria janela.
As capturas estão na pasta [`capturas/`](capturas/).

## Tela principal

Ao abrir o programa, a janela mostra os campos Título e Autor, os botões Cadastrar,
Consultar, Emprestar e Devolver e a situação "Nenhum livro cadastrado".

![Tela principal](capturas/00-tela-principal.png)

## Teste 1: cadastrar e emprestar um livro

| | |
|---|---|
| **Ação** | Digitar o título "Dom Casmurro" e o autor "Machado de Assis", clicar em Cadastrar, depois em Emprestar. Por fim, clicar em Consultar. |
| **Resultado esperado** | O livro é cadastrado com a situação "Disponível". Depois do empréstimo, a situação muda para "Emprestado". A consulta mostra título, autor e situação. |
| **Resultado obtido** | Depois de Cadastrar, a tela mostrou "Situação: Disponível". Depois de Emprestar, mostrou "Situação: Emprestado". A consulta mostrou "Título: Dom Casmurro / Autor: Machado de Assis / Situação: Emprestado". |
| **Situação** | Passou |

![Teste 1: livro emprestado](capturas/01-teste1-cadastrar-emprestar.png)

![Teste 1: consulta](capturas/01-teste1-consultar.png)

## Teste 2: clicar em Cadastrar com o título vazio

| | |
|---|---|
| **Ação** | Deixar o título vazio, digitar o autor "Machado de Assis" e clicar em Cadastrar. |
| **Resultado esperado** | O livro não é cadastrado. Aparece uma mensagem avisando que o título é obrigatório, e o programa continua aberto. |
| **Resultado obtido** | Apareceu a mensagem "O título do livro é obrigatório.". A situação continuou "Nenhum livro cadastrado" e o programa não fechou. |
| **Situação** | Passou |

![Teste 2: título vazio](capturas/02-teste2-titulo-vazio.png)

## Teste 3: emprestar um livro que já está emprestado

| | |
|---|---|
| **Ação** | Cadastrar o livro "O Cortiço", de "Aluísio Azevedo", clicar em Emprestar e clicar em Emprestar de novo. |
| **Resultado esperado** | O primeiro empréstimo funciona. No segundo, aparece uma mensagem dizendo que o livro já está emprestado, e o programa continua aberto. |
| **Resultado obtido** | Depois do primeiro clique, a situação ficou "Emprestado". No segundo clique, apareceu a mensagem "O livro "O Cortiço" já está emprestado.". A situação continuou "Emprestado" e o programa não fechou. |
| **Situação** | Passou |

![Teste 3: livro já emprestado](capturas/03-teste3-ja-emprestado.png)

## Resumo

| Teste | Resultado |
|---|---|
| 1. Cadastrar e emprestar um livro | Passou |
| 2. Cadastrar com o título vazio | Passou |
| 3. Emprestar um livro já emprestado | Passou |
