# Semana 1 — Diagrama de componentes

## Sistema e escopo

Sistema fictício de entrega de refeições inspirado no iFood. O escopo vai da consulta ao cardápio até a criação, pagamento e acompanhamento de um pedido. A solução é uma proposta didática, não uma descrição da arquitetura real do iFood.

## Componentes e responsabilidades

| Componente | Responsabilidade |
| --- | --- |
| App Cliente | Exibir cardápios, enviar o pedido e consultar seu status. |
| App Entregador | Consultar entregas atribuídas e atualizar seu andamento. |
| Balanceador de carga | Distribuir requisições entre instâncias do gateway. |
| API Gateway | Autenticar requisições e encaminhá-las aos serviços. |
| Serviço de Catálogo | Fornecer restaurantes e cardápios. |
| Serviço de Pedidos | Criar pedidos e coordenar seus estados e entregas. |
| Serviço de Pagamentos | Solicitar e registrar a autorização do pagamento. |
| Provedor de pagamento | Processar a autorização financeira externa. |
| Serviço de Entregas | Atribuir entregas e manter seu andamento. |
| Banco de dados | Persistir cardápios, pedidos, pagamentos e entregas. |
| Cache | Acelerar consultas frequentes ao catálogo. |

## Diagrama

![Diagrama UML de componentes](diagrama.svg)

As setas apontam de quem depende para quem oferece a interface. O cache é uma melhoria de infraestrutura; em caso de indisponibilidade, o catálogo consulta o banco. O banco único é um **ponto único de falha**: uma evolução seria replicá-lo e configurar failover, observando que a troca automática e a consistência entre réplicas precisam ser planejadas.

## Fluxo de uma ação

Ao confirmar um pedido, o App Cliente envia uma requisição HTTP ao balanceador, que a encaminha ao API Gateway. O gateway chama o Serviço de Pedidos, que registra o pedido, solicita a autorização ao Serviço de Pagamentos e, após a confirmação, aciona o Serviço de Entregas. O entregador consulta a entrega e atualiza o andamento pelo aplicativo; o cliente acompanha o status pelo seu app.

## Reflexão

Desenhar a arquitetura antes de programar funciona como elaborar a planta de uma casa: permite discutir responsabilidades, dependências e riscos de escala antes que mudanças se tornem caras. O diagrama cria um vocabulário comum para a equipe técnica e oferece aos stakeholders uma visão acessível do fluxo e das decisões, ajudando a alinhar expectativas e reduzir retrabalho.
