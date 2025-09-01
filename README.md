# API de Filmes

Esta API ajuda a gerenciar filmes de forma simples. 
Ela permite adicionar, listar, atualizar e remover filmes. 
Também deixa gerenciar filmes favoritos de usuários e sugere filmes por tipo. 
É útil para quem quer um catálogo de filmes com opções para favoritos e sugestões.

## Tecnologias Usadas
- Java com Spring Boot.
- MySQL para guardar os dados.

## Como Rodar
1. Instale Java e MySQL.
2. Configure o arquivo application.properties com dados do MySQL como 
usuário e senha.
3. Rode o comando ''mvn spring-boot:run'' no terminal.

## Lista de Endpoints
Esta seção apresenta a lista completa de rotas da API.
Cada rota contém o método HTTP, a URL correspondente e sua respectiva funcionalidade.
Para as rotas de criação de filmes e usuários, são fornecidos exemplos de dados que devem ser enviados.
Nas demais rotas, é descrito o comportamento esperado.

### Base Url: http://localhost:8080 

### Criar Usuário
- Método: POST
- URL: /api/usuarios
- O que faz: Adiciona um novo usuário com nome e email. Retorna o usuário criado com mensagem de sucesso ou erro se os dados estiverem errados.
- Exemplo de dados para enviar:
```json
{
  "nome": "João Silva",
  "email": "joao.silva@gmail.com"
}
```

### Criar Filme
- Método: POST
- URL: /api/filmes
- O que faz: Adiciona um novo filme com título, ano e gênero. Retorna o filme criado com mensagem de sucesso ou erro se os dados estiverem errados.
- Exemplo de dados para enviar:
```json
{
  "titulo": "Barbie",
  "ano": 2023,
  "genero": "Comédia/Fantasia"
}
```

### Listar Todos os Filmes
- Método: GET
- URL: /api/filmes
- O que faz: Mostra todos os filmes cadastrados com mensagem de sucesso ou erro se houver problema.

### Buscar Filme por ID
- Método: GET
- URL: /api/filmes/{id}
- O que faz: Mostra os detalhes de um filme específico pelo seu número. Retorna mensagem de sucesso ou erro se não encontrar.

### Atualizar Filme
- Método: PUT
- URL: /api/filmes/{id}
- O que faz: Muda os dados de um filme existente. Envie os novos dados e retorna mensagem de sucesso ou erro se não encontrar ou dados errados.

### Remover Filme
- Método: DELETE
- URL: /api/filmes/{id}
- O que faz: Apaga um filme pelo seu número. Retorna mensagem de sucesso ou erro se não encontrar.

### Recomendar Filmes por Gênero
- Método: GET
- URL: /api/filmes/recomendar/{genero}
- O que faz: Sugere filmes que têm o gênero pedido. Retorna lista com mensagem de sucesso ou erro se não encontrar nenhum.

### Adicionar Filme aos Favoritos
- Método: POST
- URL: /api/usuarios/{usuarioId}/favoritos/{filmeId}
- O que faz: Adiciona um filme à lista de favoritos de um usuário. Retorna mensagem de sucesso ou erro se usuário ou filme não existirem.

### Listar Filmes Favoritos de um Usuário
- Método: GET
- URL: /api/usuarios/{usuarioId}/favoritos
- O que faz: Mostra a lista de filmes favoritos de um usuário. Retorna mensagem de sucesso ou erro se usuário não existir.