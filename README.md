# Desafio Técnico: API de Anúncios de Produtos (Mercado Livre)

## Contexto

Este projeto é uma API RESTful desenvolvida em Java com Spring Boot, simulando um sistema de anúncios de produtos (Ads) para o Mercado Livre.

O foco principal do desafio é implementar um endpoint de busca robusto que suporte **filtros dinâmicos** e **paginação**, uma necessidade central em qualquer plataforma de e-commerce.

## 🚀 Requisitos Funcionais

A API deve permitir as seguintes operações:

1.  **Cadastrar** um novo produto (anúncio).
2.  **Buscar** um produto por seu `id` (detalhes).
3.  **Deletar** um produto.
4.  **Listar/Buscar Produtos (Endpoint Principal):**
    * Deve permitir listar todos os produtos.
    * Deve suportar **paginação** (ex: página, tamanho).
    * Deve suportar **filtros** (ex: por `categoria`, por `precoMin`, `precoMax`).
    * Os filtros devem ser **opcionais e combináveis**.

## 🛠️ Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 3** (Spring Web, Spring Data JPA)
* **H2 Database** (Banco de dados em memória)
* **Lombok**
* **Spring Validation** (Para DTOs de entrada)
* **Maven**

## 🎯 Objetivos de Aprendizado (Clean Code & SOLID)

* **Design de API (CRUD):** Implementação de endpoints RESTful padrão.
* **DTOs e Validação:** Uso do Spring Validation para garantir a integridade dos dados de entrada.
* **Pagination (Paginação):** Uso do `Pageable` do Spring Data para lidar com grandes volumes de dados de forma eficiente, retornando um objeto `Page<>`.
* **Dynamic Filtering (Filtros Dinâmicos):** Implementação de consultas dinâmicas usando **JPA Specifications**. Esta é a solução de nível sênior para evitar "if-else" no serviço ou criar múltiplos métodos no repositório.
* **Tratamento de Exceções:** Uso de `@RestControllerAdvice` para lidar com `ResourceNotFoundException`.

## Endpoints da API (Contrato)

| Método | URI | Descrição |
| :--- | :--- | :--- |
| `POST` | `/products` | Cadastra um novo produto. |
| `GET` | `/products/{id}` | Busca os detalhes de um produto específico. |
| `DELETE` | `/products/{id}` | Deleta um produto. |
| `GET` | `/products` | **Busca principal:** Lista produtos com filtros e paginação.<br> *Ex: `/products?category=eletronicos&maxPrice=500&page=0&size=10`* |
