# ADR 001 — Microsserviços para e-commerce

**Status:** Aceito.

## Contexto

Uma loja com catálogo, pedidos e pagamentos enfrenta picos sazonais e tem equipes e capacidade operacional para manter serviços independentes. O catálogo precisa escalar sem exigir a mesma escala para todos os domínios.

## Decisão

Adotar microsserviços para catálogo, pedidos e pagamentos, com responsabilidades e interfaces explícitas. Coordenar estoque e pagamento com estados, tratamento de falhas e compensações; não depender de consistência eventual para confirmar estoque disponível.

## Consequências

- **Benefícios:** escala e implantação independentes; equipes podem evoluir domínios em ritmos diferentes.
- **Custos e riscos:** maior custo operacional, latência de rede, observabilidade distribuída e complexidade de transações e recuperação. É necessário investir em monitoramento, testes de integração e gestão de falhas.
