# Microservices Architecture

```mermaid
flowchart TB
    subgraph client[Consumers]
      web[Web / Postman / Frontend]
    end

    subgraph ms[Microservices]
      auth[auth-service
porta 8081]
      cli[cliente-service
porta 8082]
    end

    subgraph shared[Shared Library]
      sec[common-security
JWT / Filter / Utils]
    end

    subgraph db[Database]
      oracle[(Oracle Database)]
    end

    web --> auth
    web --> cli
    auth --> sec
    cli --> sec
    auth --> oracle
    cli --> oracle
```
