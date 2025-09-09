# 📦 Projeto API REST com Spring Boot e MySQL - Parcelamento

Este é um projeto de exemplo de uma **API RESTful** desenvolvida com **Spring Boot**, utilizando **MySQL** como banco de dados relacional e o **IntelliJ IDEA** como ambiente de desenvolvimento.

## 🚀 Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot 3.x**
  - Spring Web
  - Spring Data JPA
  - Spring Boot DevTools
- **MySQL 8+**
- **Maven** (gerenciador de dependências)
- **IntelliJ IDEA** (IDE recomendada)

## 📚 Descrição

Esta API tem como objetivo fornecer endpoints REST para gerenciamento de recursos (ex: usuários, produtos, tarefas — dependendo do seu caso de uso). A estrutura do projeto segue as boas práticas de arquitetura MVC (Model-View-Controller), facilitando a manutenção e escalabilidade.

## 🗃️ Estrutura do Projeto

```plaintext
src
├── main
│   ├── java
│   │   └── com.exemplo.api
│   │       ├── controller
│   │       ├── model
│   │       ├── repository
│   │       ├── service
│   │       └── ApiApplication.java
│   └── resources
│       ├── application.properties
│       └── data.sql / schema.sql (opcional)
└── test

