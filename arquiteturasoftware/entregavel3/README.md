# Semana 3 — Decisões arquiteturais e trade-offs

Este refinamento mantém os contextos e escolhas da [semana 2](../entregavel2/README.md). As prioridades são hipóteses para os cenários fictícios, não medições.

## Requisitos não funcionais priorizados

| Sistema | Prioridade | Requisito e atributo de qualidade ISO/IEC 25010 associado |
| --- | --- | --- |
| E-commerce | 1 | Suportar picos sazonais — eficiência de desempenho (capacidade). |
| E-commerce | 2 | Continuar vendendo diante de falhas recuperáveis — confiabilidade (disponibilidade e tolerância a falhas). |
| E-commerce | 3 | Evitar vendas sem estoque confirmado — confiabilidade e correção funcional. |
| App bancário | 1 | Proteger acesso e dados — segurança. |
| App bancário | 2 | Registrar transferências sem perda ou duplicação — adequação funcional (correção) e confiabilidade. |
| App bancário | 3 | Rastrear operações — segurança (responsabilização). |
| Jogo multiplayer | 1 | Responder às ações com baixa latência — eficiência de desempenho (comportamento temporal). |
| Jogo multiplayer | 2 | Manter a partida disponível — confiabilidade (disponibilidade). |
| Jogo multiplayer | 3 | Validar ações e reduzir trapaças — segurança (integridade). |

O atributo prioritário é **eficiência de desempenho** para e-commerce e jogo, e **segurança** para o banco. Consistência transacional é um requisito concreto, não uma garantia automática do estilo arquitetural.

## ADRs

- [ADR 001 — E-commerce: microsserviços](adr/adr-001-ecommerce.md)
- [ADR 002 — App bancário: monolito modular](adr/adr-002-banco.md)
- [ADR 003 — Jogo multiplayer: cliente-servidor](adr/adr-003-jogo.md)

## Visão de alto nível

![Diagrama de contexto do jogo](../entregavel2/diagrama.svg)

## Reflexão

O diagrama mostra os elementos e suas relações; o ADR registra o contexto, o motivo da escolha e as consequências aceitas. Assim, futuras equipes conseguem reavaliar a decisão quando as condições mudarem. Para uma diretoria interessada em dinheiro e prazos, a defesa deve relacionar cada escolha ao impacto esperado: por exemplo, implantação independente pode reduzir o tempo de entrega de uma mudança, mas exige investimento em operação. Valores e economias precisam ser estimados e validados antes de serem prometidos.
