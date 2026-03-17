# Infra Docker

```mermaid
flowchart LR
    DockerCompose[docker compose up -d] --> Oracle[jdbc:oracle:thin:@localhost:1521]
    Oracle --> DB[(XEPDB1)]
    DB --> T1[(app_user)]
    DB --> T2[(cliente)]
    DB --> T3[(endereco_cliente)]
```
