# API — entregáveis 1 a 6

API em Java 21 e Spring Boot para cadastro de alunos, cursos, categorias e produtos.

## Executar

Abra esta pasta no IntelliJ como projeto Maven e execute `AulaSbApplication`, ou execute `./mvnw spring-boot:run`. É necessário ter Java 21 e PostgreSQL. Configure a URL e o usuário em `src/main/resources/application.properties` e defina a variável de ambiente `DB_PASSWORD` com a senha do PostgreSQL antes de executar; o banco configurado inicialmente é `estudos`. No IntelliJ, adicione `DB_PASSWORD` em **Run → Edit Configurations → Environment variables**.

## Rotas

| Método | Rota | Descrição |
| --- | --- | --- |
| POST | `/curso` | Cadastrar curso: `{"nome":"Java","valor":100.0}` |
| POST | `/api/aluno` | Cadastrar aluno: `{"nome":"Ana","idade":20,"ra":123,"idCurso":1}` |
| GET | `/api/aluno` | Listar alunos (rota original) |
| GET | `/api/alunos` | Listar alunos com paginação, filtros e ordenação |
| GET | `/api/aluno/{id}` | Buscar aluno |
| POST | `/api/categoria` | Cadastrar categoria: `{"nome":"Livros"}` |
| POST | `/api/produto` | Cadastrar produto: `{"nome":"Livro","categoriaId":1}` |

Para cadastrar um aluno, crie um curso primeiro e use o ID dele. Os campos obrigatórios são validados antes de chamar o serviço ou salvar no banco.

## Erros

Todos os erros tratados usam o mesmo formato, com `status`, `error`, `message`, `details` e `timestamp`. Exemplo de `400`:

```json
{
  "status": 400,
  "error": "VALIDATION_ERROR",
  "message": "Os dados fornecidos são inválidos.",
  "details": [{"field": "idade", "message": "A idade deve ser maior que zero."}],
  "timestamp": "2026-12-09T12:00:00Z"
}
```

JSON inválido retorna 400; rota ou aluno inexistente retorna 404; curso ou categoria inexistente na criação retorna 422; falhas inesperadas retornam 500 com mensagem genérica. Os detalhes da falha 500 são registrados somente no log do servidor.

## Testes

Execute `./mvnw -Dtest=ApiErrosTest test` para testar validação, JSON inválido, rota inexistente, regra de negócio e erro interno sem depender do banco. O teste de contexto completo também requer o PostgreSQL configurado.

## Reflexão

Expor o stack trace revela caminhos internos, classes, bibliotecas e outras informações que podem ajudar um atacante a identificar vulnerabilidades. Por isso, a API registra esses detalhes internamente e retorna uma mensagem genérica ao cliente. Um formato consistente de erro permite que o frontend identifique o tipo de falha e os campos inválidos automaticamente, exibindo mensagens adequadas sem depender de interpretações diferentes para cada rota.


## Paginação, filtros e ordenação

`GET /api/alunos` retorna somente a página solicitada. Exemplo:

```
GET /api/alunos?page=1&limit=10&sort=nome&order=asc&nome=ana&minIdade=18&maxIdade=30
```

- `page`: página a partir de 1; padrão 1.
- `limit`: itens por página; padrão 10, limitado a 100.
- `sort`: `id`, `nome`, `idade` ou `ra`; padrão `id`.
- `order`: `asc` ou `desc`; padrão `asc`.
- `nome`: busca parcial sem diferenciar maiúsculas e minúsculas.
- `minIdade` e `maxIdade`: intervalo inclusivo de idade.

A resposta contém `data` e `meta` com `totalItems`, `itemsPerPage`, `currentPage`, `totalPages` e os links `first`, `prev`, `next` e `last`. Quando não há página anterior ou próxima, o link correspondente é `null`. Em uma consulta sem resultados, `totalPages` é 0 e `first` e `last` apontam para a página 1. Parâmetros inválidos retornam erro 400 no formato padrão. A rota original `/api/aluno` permanece disponível para compatibilidade.

Para executar os testes de paginação e tratamento de erros sem PostgreSQL: `./mvnw -Dtest=AlunosPaginacaoTest,ApiErrosTest test`.

## Reflexão sobre paginação

Retornar todos os registros de uma vez pode consumir memória até causar uma falha por falta de memória (OOM), sobrecarregar o banco e congestionar a rede. Paginar limita o volume enviado por requisição. Metadados previsíveis informam o total, a página atual e os caminhos de navegação, permitindo que o frontend reutilize componentes de paginação sem precisar adivinhar se existem mais resultados.
