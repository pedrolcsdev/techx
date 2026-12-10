# ADR 003 — Cliente-servidor para jogo multiplayer

**Status:** Aceito.

## Contexto

Jogadores compartilham partidas em tempo real, exigindo resposta rápida e uma fonte confiável para validar o estado do jogo.

## Decisão

Adotar cliente-servidor com servidor autoritativo por partida. Clientes enviam ações e recebem atualizações por conexão persistente; o transporte e a distribuição regional serão validados conforme os requisitos de latência.

## Consequências

- **Benefícios:** validação central de regras e sincronização de estado; capacidade de distribuir partidas entre servidores.
- **Custos e riscos:** custo de infraestrutura e operação regional; falha do servidor pode interromper a partida; latência depende da rede e da distância dos jogadores.
