**Criação de API REST com Spring Boot no VS Code | APP Biblioteca**


**Objetivo do Projeto**

Desenvolver uma API REST de Biblioteca Universitária utilizando Spring Boot, aplicando arquitetura em camadas e integração com banco de dados em memória (H2).

**Tecnologias Utilizadas**

- Java 17

- Spring Boot

- Maven (com Maven Wrapper)

- Spring Web

- Spring Data JPA

- H2 Database

- Lombok

- VS Code

**Como Executar o Projeto**

Pré-requisitos:

- Java 17 instalado

- Maven Wrapper incluído no projeto

- VS Code com extensões Java e Spring Boot


Verificar versão do Java:

java -version


Executar a aplicação:

No terminal, dentro da pasta do projeto:

- Windows

.\mvnw.cmd spring-boot:run

- Linux / macOS
  
./mvnw spring-boot:run


Aplicação disponível em:

http://localhost:8081


**Funcionalidades Implementadas**

A API permite:

✔ Listar livros

✔ Buscar livro por ID

✔ Cadastrar livro

✔ Atualizar livro

✔ Remover livro

✔ Simular empréstimo de livro

✔ Simular devolução de livro

✔ Endpoint de teste da API


**Endpoints Disponíveis**

-Teste da API

GET /livros/teste

Retorna mensagem indicando que a API está ativa.


- Listar todos os livros
  
GET /livros

- Buscar livro por ID
  
GET /livros/{id}

- Cadastrar novo livro
  
POST /livros

- Atualizar livro
  
PUT /livros/{id}

- Remover livro
  
DELETE /livros/{id}

- Emprestar livro
  
PUT /livros/{id}/emprestar

- Devolver livro
  
PUT /livros/{id}/devolver


**Exemplos de Testes Realizados**

Os testes foram executados utilizando ferramenta Postman


Fluxos validados:

✔ Consulta de catálogo

✔ Cadastro de livro

✔ Consulta por ID

✔ Atualização

✔ Empréstimo

✔ Devolução

✔ Remoção
