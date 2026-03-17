# Fluxo Batch de Clientes

```mermaid
sequenceDiagram
    actor Usuario
    participant ClienteController
    participant ClienteService
    participant Oracle

    Usuario->>ClienteController: POST /api/clientes/batch
    ClienteController->>ClienteService: createBatch(list)
    ClienteService->>ClienteService: validar emails duplicados
    ClienteService->>Oracle: verificar emails existentes
    loop para cada cliente
        ClienteService->>Oracle: INSERT cliente + endereco_cliente
    end
    ClienteService-->>ClienteController: lista criada
    ClienteController-->>Usuario: 201 Created
```
