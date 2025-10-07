
Exercício – CRUD em Memória (Camada Controller)
Objetivo: Criar uma API REST com CRUD completo (Create, Read, Update, Delete)
 usando apenas a camada Controller e uma lista em memória — sem banco.

Instruções
Crie o projeto Spring Boot com dependência Spring Web.


- Crie a classe Produto com os campos:

 Long id, String nome, double preco, int quantidade;

- Crie o ProdutoController com endpoint base /produtos.
Mantenha os produtos em uma lista:


 private List<Produto> produtos = new ArrayList<>();

Endpoints obrigatórios
Método
Endpoint
Descrição
GET
/produtos
Lista todos
GET
/produtos/{id}
Busca por ID
POST
/produtos
Adiciona novo
PUT
/produtos/{id}
Atualiza existente
DELETE
/produtos/{id}
Remove por ID

Use ResponseEntity para retornar status adequados (200, 201, 404).

Adicione uma rota de busca:
 GET /produtos/search?nome=mouse → filtra por nome.

Adicionar no github e Anexar apena o repositório na tarefa.
