# Fluxo CRUD de Cliente

```mermaid
sequenceDiagram
    actor Usuario
    participant JwtFilter
    participant ClienteController
    participant ClienteService
    participant ClienteRepository
    participant Oracle

    Usuario->>JwtFilter: Authorization Bearer token
    JwtFilter->>JwtFilter: validar token
    JwtFilter-->>ClienteController: usuario autenticado
    Usuario->>ClienteController: POST /api/clientes
    ClienteController->>ClienteService: create(request)
    ClienteService->>ClienteRepository: save(cliente)
    ClienteRepository->>Oracle: INSERT cliente + endereco_cliente
    Oracle-->>ClienteRepository: ok
    ClienteRepository-->>ClienteService: cliente salvo
    ClienteService-->>ClienteController: response
    ClienteController-->>Usuario: 201 Created
```
