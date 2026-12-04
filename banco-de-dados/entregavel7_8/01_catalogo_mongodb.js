const produtos = db.getSiblingDB("ecommerce_catalogo").produtos;

produtos.deleteMany({ demo: true });

produtos.insertMany([
  {
    nome: "Fone Bluetooth Wave",
    descricao: "Fone sem fio com cancelamento de ruído e bateria duradoura.",
    preco: 249.9,
    tags: ["eletrônicos", "áudio", "promoção"],
    fabricante: { nome: "SomTech", pais: "Brasil" },
    variacoes: [
      { tamanho: "M", cor: "Azul", estoque: 12 },
      { tamanho: "G", cor: "Preto", estoque: 8 }
    ],
    demo: true
  },
  {
    nome: "Teclado Mecânico Compact",
    descricao: "Teclado compacto com iluminação RGB para jogos e trabalho.",
    preco: 389.9,
    tags: ["eletrônicos", "informática", "jogos"],
    fabricante: { nome: "KeyLab", pais: "Taiwan" },
    variacoes: [
      { tamanho: "M", cor: "Azul", estoque: 5 },
      { tamanho: "G", cor: "Branco", estoque: 3 }
    ],
    demo: true
  },
  {
    nome: "Mochila Urbana 20L",
    descricao: "Mochila resistente com espaço para notebook.",
    preco: 179.9,
    tags: ["acessórios", "viagem", "promoção"],
    fabricante: { nome: "Trilha", pais: "Brasil" },
    variacoes: [
      { tamanho: "M", cor: "Verde", estoque: 9 },
      { tamanho: "G", cor: "Preto", estoque: 4 }
    ],
    demo: true
  }
]);

if (produtos.countDocuments({ demo: true }) !== 3) {
  throw new Error("Confira os produtos inseridos.");
}

produtos.createIndex({ preco: 1 }, { name: "idx_preco" });
produtos.createIndex({ nome: "text", descricao: "text" }, { name: "idx_texto" });

print("Produtos de R$ 150 a R$ 300:");
produtos.find(
  { demo: true, preco: { $gt: 150, $lt: 300 } },
  { _id: 0, nome: 1, preco: 1 }
).toArray();

print("Produtos em promoção:");
produtos.find(
  { demo: true, tags: "promoção" },
  { _id: 0, nome: 1, tags: 1 }
).toArray();

print("Busca por bluetooth:");
produtos.find(
  { demo: true, $text: { $search: "bluetooth" } },
  { _id: 0, nome: 1, descricao: 1 }
).toArray();

print("Produtos com variação M na cor azul:");
produtos.find(
  {
    demo: true,
    variacoes: { $elemMatch: { tamanho: "M", cor: "Azul" } }
  },
  { _id: 0, nome: 1, variacoes: 1 }
).toArray();

print("Uso do índice de preço:");
produtos.find({ demo: true, preco: { $gt: 150, $lt: 300 } })
  .hint("idx_preco")
  .explain("executionStats");
