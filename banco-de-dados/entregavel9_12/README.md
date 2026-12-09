# Recomendações e carrinho — Semanas 9 e 12

## Grafo

O arquivo `01_grafo.cypher` cria usuários, produtos e as relações `AMIGO_DE` e `COMPROU`. A primeira consulta encontra amigos de amigos da Ana que compraram o teclado. A amizade é consultada nos dois sentidos. A segunda sugere produtos comprados por pessoas que compraram algum produto em comum com ela.

Com o Neo4j em execução, rode na raiz do repositório:

```bash
cypher-shell -u neo4j -f banco-de-dados/entregavel9_12/01_grafo.cypher
```

Informe a senha quando solicitada. Os IDs usados no exemplo devem estar livres no banco.

## Carrinho

No Redis, a chave segue o padrão `cart:user:{id}`. Ela guarda um hash em que cada campo é um ID de produto e o valor é a quantidade. O arquivo `02_carrinho.redis` adiciona itens, lê o carrinho e define uma expiração de 24 horas. Depois, apaga a chave para representar a invalidação após o checkout.

Com o Redis em execução, rode na raiz do repositório:

```bash
redis-cli < banco-de-dados/entregavel9_12/02_carrinho.redis
```

O exemplo usa e apaga a chave `cart:user:1`. Num sistema real, a chave deve ser apagada somente depois que o pedido for salvo com sucesso no banco principal. O TTL também remove carrinhos abandonados.

## Para pensar

Um banco de grafos navega diretamente pelas relações entre os nós. Para encontrar amigos de amigos, isso evita montar vários JOINs para percorrer os relacionamentos, embora o desempenho dependa dos dados e da consulta.

O Redis mantém o carrinho em memória, permitindo leituras e escritas rápidas, muitas vezes na ordem de microssegundos. Isso reduz os acessos ao banco principal e deixa a experiência mais ágil. Como o cache pode expirar ou ser perdido, o pedido finalizado precisa ser salvo de forma persistente.

## Repositório

[Ver o repositório no GitHub](https://github.com/pedrolcsdev/techx)
