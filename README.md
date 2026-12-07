# Sistema de Biblioteca

Trabalho de Programação Orientada a Objetos em Java.

## Integrantes

- Bernardo Lucas
- Davi
- Guilherme
- Brandon
- Bernardo

## Descrição

Programa com janela gráfica (Java Swing) para controlar um livro de uma biblioteca.
O usuário cadastra um livro com título e autor, consulta os dados dele e registra
o empréstimo e a devolução. O programa não deixa fazer operações inválidas, como
cadastrar um livro sem título ou emprestar um livro que já está emprestado: nesses
casos ele mostra uma mensagem de aviso e continua funcionando.

O projeto tem três classes:

- `Livro`: guarda o título, o autor e se o livro está disponível. Tem as regras de empréstimo e devolução.
- `TelaBiblioteca`: a janela, com os campos, os botões e o texto da situação.
- `Main`: abre a janela.

## Funcionalidades

- **Cadastrar**: cria o livro com o título e o autor digitados. Título ou autor vazio não é aceito.
- **Consultar**: mostra o título, o autor e a situação do livro (Disponível ou Emprestado).
- **Emprestar**: marca o livro como emprestado. Avisa se ele já estiver emprestado.
- **Devolver**: marca o livro como disponível. Avisa se ele já estiver disponível.
- Se o usuário clicar em Consultar, Emprestar ou Devolver antes de cadastrar um livro, aparece o aviso "Cadastre um livro primeiro".
- Os erros são mostrados em uma janela de mensagem (`JOptionPane`), sem fechar o programa.

## Como compilar e executar

Pelo terminal, dentro da pasta do projeto:

```
javac -encoding UTF-8 *.java
java Main
```

Também dá para abrir a pasta em uma IDE (NetBeans, Eclipse, IntelliJ ou VS Code) e executar a classe `Main`.

## Versão do Java

Testado com o Java 21 (Eclipse Temurin 21.0.13). Funciona a partir do Java 8.

## Testes

Foram feitos três testes na janela do programa, e os três passaram.
A ação, o resultado esperado, o resultado obtido e as capturas de cada um estão em [TESTES.md](TESTES.md).

| Teste | Resultado |
|---|---|
| 1. Cadastrar e emprestar um livro | Passou |
| 2. Cadastrar com o título vazio | Passou |
| 3. Emprestar um livro já emprestado | Passou |

![Tela principal](capturas/00-tela-principal.png)

## Contribuição de cada um

| Integrante | Contribuição |
|---|---|
| Bernardo Lucas | Classe `Livro`: atributos privados, construtor que recusa título ou autor vazio, métodos de consulta, `emprestar()` e `devolver()` com exceções e mensagens claras. |
| Davi | Parte visual da `TelaBiblioteca`: janela, rótulos, campos de texto, os quatro botões e o texto da situação. |
| Guilherme | Eventos dos botões na `TelaBiblioteca`: cadastrar, consultar, emprestar e devolver, com `try` e `catch` e mensagens em `JOptionPane`. |
| Brandon | Classe `Main` e diagrama de classes UML de `Livro`, `TelaBiblioteca` e `Main`. |
| Bernardo | Testes, relatório de testes, capturas de tela, este README e a entrega do arquivo zip no AVA. |

## Declaração de uso de IA

Neste trabalho, foi usada a ferramenta de inteligência artificial Claude (Anthropic) em três frentes. Na organização do grupo, ela ajudou a separar as atividades e a verificar se todos os integrantes realizaram as suas partes conforme solicitado. Como suporte e aprendizado, ela ajudou os membros a entender o conteúdo e a resolver dúvidas durante o desenvolvimento. Na parte de testes, README e entrega, a ferramenta Claude Code ajudou a rodar os testes na janela do programa, tirar as capturas de tela e escrever o relatório de testes e este README. Os resultados foram conferidos pelo integrante responsável.
