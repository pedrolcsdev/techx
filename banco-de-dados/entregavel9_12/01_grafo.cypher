MERGE (ana:Usuario {id: 1}) SET ana.nome = 'Ana'
MERGE (bruno:Usuario {id: 2}) SET bruno.nome = 'Bruno'
MERGE (carla:Usuario {id: 3}) SET carla.nome = 'Carla'
MERGE (fone:Produto {id: 1}) SET fone.nome = 'Fone Bluetooth'
MERGE (teclado:Produto {id: 2}) SET teclado.nome = 'Teclado Mecânico'
MERGE (ana)-[:AMIGO_DE]->(bruno)
MERGE (bruno)-[:AMIGO_DE]->(carla)
MERGE (ana)-[:COMPROU]->(fone)
MERGE (carla)-[:COMPROU]->(fone)
MERGE (carla)-[:COMPROU]->(teclado);

MATCH (usuario:Usuario {id: 1})-[:AMIGO_DE]-(amigo:Usuario)-[:AMIGO_DE]-(amigoDoAmigo:Usuario)-[:COMPROU]->(produto:Produto {id: 2})
WHERE amigoDoAmigo <> usuario AND amigoDoAmigo <> amigo
RETURN DISTINCT amigoDoAmigo.nome AS amigo_do_amigo, produto.nome AS produto;

MATCH (usuario:Usuario {id: 1})-[:COMPROU]->(emComum:Produto)<-[:COMPROU]-(outro:Usuario)-[:COMPROU]->(sugestao:Produto)
WHERE outro <> usuario AND NOT (usuario)-[:COMPROU]->(sugestao)
RETURN DISTINCT sugestao.nome AS produto_sugerido;
