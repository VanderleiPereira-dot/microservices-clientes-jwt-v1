# Visao Geral

```mermaid
flowchart LR
    U[Usuario / Cliente API] --> A[auth-service]
    U --> C[cliente-service]
    A --> O[(Oracle)]
    C --> O
    C --> S[common-security]
    A --> S
```
