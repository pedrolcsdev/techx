# Semana 2 — Estilos arquiteturais e estudo de caso

Os sistemas são fictícios; as escolhas abaixo consideram os contextos e restrições descritos, não resultados de medições reais.

## E-commerce

**Contexto:** loja on-line com catálogo, carrinho, pedidos e pagamentos, sujeita a picos sazonais. Supõe-se uma equipe com experiência operacional e volume suficiente para justificar serviços independentes.

**Requisitos críticos:** escalabilidade elástica, disponibilidade, tolerância a falhas e atualização eventual de catálogo e estoque. A confirmação de compra exige controle consistente do estoque e do pagamento; consistência eventual não significa aceitar venda ilimitada de itens esgotados.

**Estilo: microsserviços.** Catálogo, pedidos e pagamentos podem evoluir e escalar separadamente. Para o negócio, isso facilita atender picos e permite entregas independentes por equipe. Em contrapartida, comunicação de rede, observabilidade, implantação e tratamento de falhas ficam mais complexos; transações entre serviços exigem coordenação e compensação. Para uma loja pequena, um monolito modular poderia custar menos.

## Aplicativo bancário

**Contexto:** aplicativo para consultar saldo e fazer transferências, operado por uma equipe que prioriza controle e confiabilidade das transações.

**Requisitos críticos:** segurança, consistência transacional, auditoria, disponibilidade e proteção de dados.

**Estilo: monolito modular.** Módulos de contas, transferências e auditoria compartilham uma aplicação com limites claros; operações financeiras podem usar transações ACID no banco. Para o negócio, isso simplifica implantação, testes integrados e operação inicial. O custo é acoplamento potencial e necessidade de escalar e implantar a aplicação como unidade; modularidade e controles de segurança precisam ser mantidos ativamente. O estilo, sozinho, não garante segurança nem conformidade.

## Jogo multiplayer

**Contexto:** jogo de partidas em tempo real com vários jogadores por sala e servidor autoritativo.

**Requisitos críticos:** baixa latência, sincronização de estado, disponibilidade das partidas e resistência a manipulações do cliente.

**Estilo: cliente-servidor.** Clientes enviam ações a um servidor autoritativo, que valida ações e distribui o estado da partida por uma conexão persistente. Isso oferece ao negócio uma experiência responsiva e controle central sobre regras e trapaças. Em troca, há custo de servidores, necessidade de escolher regiões próximas dos jogadores e risco de uma partida ser interrompida se seu servidor falhar. WebSocket é uma opção de transporte, a validar conforme as exigências do jogo.

### Diagrama de blocos

![Comunicação do jogo multiplayer](diagrama.svg)

## Reflexão

Não há arquitetura perfeita para todos os problemas: cada estilo troca benefícios por custos. Microsserviços favorecem autonomia e escala independente, mas exigem infraestrutura e operação mais sofisticadas; um monolito simplifica o início, mas pode se tornar difícil de mudar sem limites internos. Orçamento, tamanho e experiência da equipe, prazo e estágio do negócio determinam quais custos são aceitáveis e quando uma solução deve evoluir.
