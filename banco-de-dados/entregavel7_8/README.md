# Catálogo de produtos no MongoDB — Semanas 7 e 8

## Como executar

Com o MongoDB aberto, rode este comando na pasta principal do repositório:

```bash
mongosh banco-de-dados/entregavel7_8/01_catalogo_mongodb.js
```

O script cria os dados no banco `ecommerce_catalogo`, na collection `produtos`. Se rodar de novo, ele apaga e insere novamente só os produtos de exemplo.

## O que tem no catálogo

Cadastrei três produtos. Cada um tem uma lista de tags, um subdocumento com os dados do fabricante e uma lista de variações de tamanho e cor.

O script cria um índice para o preço e outro para pesquisar palavras no nome e na descrição. Também faz buscas por faixa de preço, por tag e por texto. A consulta com `$elemMatch` encontra produtos que têm uma variação tamanho M e cor Azul.

No final, o `.explain("executionStats")` mostra os dados da consulta por preço. O `hint` pede ao MongoDB para usar o índice `idx_preco`; no resultado, `totalKeysExamined` mostra quantas chaves foram verificadas.

## Embedding e Referencing

Com **embedding**, os dados ficam dentro do mesmo documento. Usei isso para guardar o fabricante e as variações junto do produto, já que essas informações costumam ser consultadas com ele.

Com **referencing**, um documento guarda o ID de outro. Isso pode ser útil para ligar pedidos a clientes e produtos, que aparecem em vários pedidos, em relações muitos-para-muitos ou podem mudar com o tempo. Assim, os dados não precisam ser repetidos em cada pedido. O MongoDB não confere essas referências automaticamente; essa parte fica por conta da aplicação.

## Repositório

[Ver a pasta entregavel7_8 no GitHub](https://github.com/pedrolcsdev/techx/tree/main/banco-de-dados/entregavel7_8)
