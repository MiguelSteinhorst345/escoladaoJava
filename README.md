# Projeto Escola utilizando DAO - Java + JDBC

Este projeto foi desenvolvido para demonstrar na prática como funciona a **arquitetura em camadas** utilizando **Java** e **MySQL**, aplicando o padrão **DAO(Data Access Object**.

o sistema permite cadastrar alunos e listar alunos armazenados em um banco de dados

--- 

## Objetivos do Projeto

- Separar responsabilidades no código
- Demonstrar a camunicação entre Java e Banco de Dados
- Aplicar boas práticas como:
- DAO
- Model
- Factory de conexão
- Evitar SQL injection
- Facilitar a manutenção e evolução do sistemas
---

## Estrutura do projeto 



---

## Descrição das Camadas 

- Main (app)

  Responsável por:

  Interagir com o usuário via console

  Receber dados

  Chamar o DAO para salvar e listar alunos

  Não contém SQL, apenas regras de fluxo de aplicação

  - Aluno (model)
 
    Representa a tabela alunos do banco de dados.

    Contém:

    Atributos(id,nome)

    Construtores

    Getters e Setters
