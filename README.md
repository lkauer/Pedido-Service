# Pedido Service

API REST simples para gerenciamento de pedidos, criada como um micro-projeto para demonstrar boas práticas com Java, Spring Boot e uma arquitetura inspirada em DDD.

## Tecnologias

- Java 17
- Spring Boot
- Spring Data JPA
- Maven
- JUnit 5
- Mockito
- Banco em memória (H2)

## Arquitetura

O projeto segue uma separação clara de responsabilidades:

- Controller: exposição dos endpoints REST
- Service: regras de negócio
- Domain: entidades, repositórios e objetos de valor
- Infra: implementação de acesso a dados

## Funcionalidades

- Criar pedido
- Listar pedidos
- Buscar pedido por ID

## Como executar o projeto

Na raiz do projeto, execute:

mvn spring-boot:run

A aplicação estará disponível em:

http://localhost:8080

## Testes

Para executar os testes unitários:

mvn test

## Exemplos de uso

Criar pedido:

curl -X POST http://localhost:8080/pedidos \
-H "Content-Type: application/json" \
-d '{ "descricao": "Pedido de teste", "valor": 150.00 }'

Listar pedidos:

curl http://localhost:8080/pedidos

Buscar pedido por ID:

curl http://localhost:8080/pedidos/1