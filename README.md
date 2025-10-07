# Exercício: CRUD em Memória (Camada Controller)

## 🚀 Objetivo do Projeto

O objetivo deste exercício é criar uma **API REST** completa que implemente as operações **CRUD** (Create, Read, Update, Delete) para a entidade `Produto`.

**Restrição Principal:** O CRUD deve ser implementado utilizando **apenas a camada Controller** e persistindo os dados em uma **lista em memória** (`List<Produto>`), sem a utilização de banco de dados ou outras camadas de serviço/repositório.

## 🛠️ Tecnologias e Dependências

O projeto deve ser um aplicativo **Spring Boot** utilizando a seguinte dependência principal:

* **Spring Web** (para criar a API RESTful).

## 📦 Estrutura da Entidade (`Produto`)

Crie a classe `Produto` com os seguintes campos:

| Campo | Tipo | Descrição |
| :--- | :--- | :--- |
| `id` | `Long` | Identificador único do produto. |
| `nome` | `String` | Nome do produto. |
| `preco` | `double` | Preço unitário do produto. |
| `quantidade` | `int` | Quantidade em estoque. |

## 💻 Implementação do Controller

Crie a classe `ProdutoController` com o endpoint base `/produtos`. O armazenamento dos dados deve ser feito em uma lista interna ao Controller:

```java
private List<Produto> produtos = new ArrayList<>();
