# ADR 002 — Monolito modular para app bancário

**Status:** Aceito.

## Contexto

O banco precisa oferecer consultas e transferências seguras, consistentes e auditáveis, mantendo a operação inicial sob controle.

## Decisão

Adotar um monolito modular com limites entre contas, transferências e auditoria. Usar transações ACID para alterações financeiras e controles explícitos de autenticação, autorização e registro de auditoria.

## Consequências

- **Benefícios:** implantação e operação mais simples; transações locais facilitam a consistência financeira.
- **Custos e riscos:** implantação e escala da aplicação como unidade; mudanças podem gerar acoplamento entre módulos. Segurança, recuperação e auditoria exigem implementação e verificação próprias.
