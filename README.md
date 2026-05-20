# 📊 Projeto BancoDados

Este repositório contém um projeto focado na modelagem, criação e manipulação de tabelas em um banco de dados relacional **MySQL**. O projeto foi totalmente desenvolvido utilizando o **Visual Studio Code (VS Code)** integrado ao ambiente de desenvolvimento **Java**, aplicando conceitos fundamentais de Engenharia de Software e Banco de Dados.

---

## 🚀 Tecnologias e Ferramentas Utilizadas

* **Java:** Linguagem de programação utilizada para a lógica e conexão/integração com o ecossistema do banco de dados.
* **MySQL:** Sistema de Gerenciamento de Banco de Dados Relacional (SGBDR) usado para estruturar e armazenar os dados.
* **Visual Studio Code (VS Code):** Ambiente de Desenvolvimento Integrado (IDE) leve e altamente customizável utilizado para codificar os scripts SQL e códigos Java.
* **Extensões do VS Code:** Utilização de ferramentas como *MySQL Management Tool* ou *Database Client* para execução direta de queries de dentro do editor.

---

## 🛠️ Funcionalidades do Projeto

O projeto exercita e demonstra as seguintes capacidades em SQL:
1.  **DDL (Data Definition Language):** Criação de bancos de dados (`CREATE DATABASE`) e estruturação de tabelas (`CREATE TABLE`) com restrições apropriadas (Chaves Primárias, Chaves Estrangeiras, `NOT NULL`, etc.).
2.  **DML (Data Manipulation Language):** Inserção de registros (`INSERT`), atualização de dados (`UPDATE`) e deleção (`DELETE`).
3.  **DQL (Data Query Language):** Consultas personalizadas (`SELECT`) com filtros, ordenação e junções de tabelas se aplicável.

---

## 📁 Estrutura do Repositório

O projeto está organizado da seguinte forma:

```text
├── sql/
│   ├── criacao_tabelas.sql    # Scripts de criação do banco de dados e tabelas
│   └── consultas_dados.sql     # Queries de exemplo e manipulação de dados
├── src/
│   └── Main.java               # Classe Java para testes ou conexão com o banco (se aplicável)
└── README.md                   # Documentação do projeto
