# Sistema de Cadastro de Alunos – Academia

## Sobre o projeto

Este projeto consiste em um sistema desktop desenvolvido em Java para realizar o cadastro de alunos de uma academia. A aplicação possui uma interface gráfica que permite inserir informações dos alunos, armazená-las em um banco de dados SQLite e apresentar os dados cadastrados no formato JSON.

O sistema foi desenvolvido como atividade acadêmica, com o objetivo de praticar conceitos de programação Java, interfaces gráficas e integração com banco de dados.

## Funcionalidades

O sistema possui as seguintes funcionalidades:

- **Incluir:** registra os dados do aluno no banco de dados SQLite.
- **Limpar:** limpa os campos preenchidos na interface.
- **Apresenta Dados:** converte os dados informados na tela para o formato JSON e os apresenta em uma janela de diálogo.
- **Sair:** encerra a aplicação.

## Dados do aluno

O formulário de cadastro possui os seguintes campos:

| Campo | Tipo de dado |
|---|---|
| Nome | String |
| Idade | int |
| Peso | float |
| Altura | float |
| Objetivo | String |

## Tecnologias utilizadas

- **Java:** linguagem de programação utilizada no desenvolvimento.
- **Apache NetBeans:** ambiente de desenvolvimento integrado (IDE).
- **Maven:** gerenciamento de dependências e construção do projeto.
- **SQLite:** banco de dados utilizado para armazenar os registros dos alunos.
- **JSON:** formato utilizado para representar os dados apresentados pela aplicação.

## Banco de dados

O sistema utiliza SQLite para armazenar os dados dos alunos cadastrados.

Os registros podem ser consultados por meio do DB Browser for SQLite, permitindo visualizar as informações inseridas na tabela do banco de dados.

## Como executar o projeto

1. Clone ou baixe este repositório.
2. Abra o Apache NetBeans.
3. Importe o projeto como um projeto Maven existente.
4. Aguarde o carregamento das dependências.
5. Execute a classe principal da aplicação.

## Objetivo acadêmico

A atividade tem como finalidade aplicar conhecimentos de Java na construção de uma aplicação com interface gráfica, persistência de dados em banco de dados e manipulação de informações no formato JSON.
