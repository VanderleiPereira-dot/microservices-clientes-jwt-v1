# 🚀 START HERE - Roteiro de Aprendizagem

Bem-vindo ao projeto **microservices-clientes-jwt-v1**! Este documento apresenta um roteiro estruturado para compreender a arquitetura, fluxos e implementação.

## 📚 Roteiro de Aprendizagem

```mermaid
graph TD
    START["🎯 START<br/>microservices-clientes-jwt-v1"] --> INTRO["1️⃣ Visão Geral<br/>01-visao-geral.md"]
    
    INTRO --> ARCH["2️⃣ Arquitetura<br/>05-microservices-architecture.md"]
    ARCH --> DOMAIN["3️⃣ Modelo de Domínio<br/>07-modelo-dominio.md"]
    
    DOMAIN --> AUTH["4️⃣ Fluxo de Autenticação<br/>02-fluxo-autenticacao.md"]
    AUTH --> CRUD["5️⃣ Fluxo CRUD de Cliente<br/>03-fluxo-crud-cliente.md"]
    
    CRUD --> BATCH["6️⃣ Fluxo Batch<br/>04-fluxo-batch-clientes.md"]
    BATCH --> INFRA["7️⃣ Infra & Docker<br/>06-infra-docker.md"]
    
    INFRA --> CODE["💻 Explorar o Código<br/>auth-service, cliente-service"]
    CODE --> HANDS["🔨 Hands-On<br/>Build, Deploy & Test"]
    HANDS --> END["✅ Pronto para<br/>Contribuir!"]
    
    style START fill:#ff6b6b,color:#fff
    style END fill:#51cf66,color:#fff
    style INTRO fill:#4dabf7,color:#fff
    style ARCH fill:#4dabf7,color:#fff
    style DOMAIN fill:#ffd93d,color:#000
    style AUTH fill:#ff922b,color:#fff
    style CRUD fill:#ff922b,color:#fff
    style BATCH fill:#ff922b,color:#fff
    style INFRA fill:#9b59b6,color:#fff
    style CODE fill:#00adb5,color:#fff
    style HANDS fill:#00adb5,color:#fff
```

---

## 🎓 Módulos de Aprendizagem

### **Módulo 1: Fundamentos** 🧭
| Arquivo | Descrição | Tempo |
|---------|-----------|-------|
| `01-visao-geral.md` | Visão macroscópica: serviços, componentes e fluxos | 5 min |
| `05-microservices-architecture.md` | Arquitetura detalhada: topologia dos microserviços | 10 min |

### **Módulo 2: Design & Domínio** 🏗️
| Arquivo | Descrição | Tempo |
|---------|-----------|-------|
| `07-modelo-dominio.md` | Entidades, repositórios e relacionamentos | 10 min |

### **Módulo 3: Fluxos de Negócio** 🔄
| Arquivo | Descrição | Tempo |
|---------|-----------|-------|
| `02-fluxo-autenticacao.md` | JWT, segurança, geração de tokens | 15 min |
| `03-fluxo-crud-cliente.md` | Create, Read, Update, Delete com filtro JWT | 15 min |
| `04-fluxo-batch-clientes.md` | Operações em lote e orquestração | 10 min |

### **Módulo 4: Infraestrutura** 🔧
| Arquivo | Descrição | Tempo |
|---------|-----------|-------|
| `06-infra-docker.md` | Docker Compose, variáveis de ambiente, containers | 10 min |

### **Módulo 5: Prática** 💪
| Tarefa | Descrição |
|--------|-----------|
| **Build Local** | `mvn clean package` nos 3 módulos |
| **Run com Docker** | `docker-compose up` + teste endpoints |
| **Integração** | Testar fluxo completo (auth → cliente CRUD) |
| **Explorar Código** | Estrutura de pacotes, padrões, testes |

---

## 🗺️ Mapa Interativo dos Fluxos

```mermaid
graph LR
    subgraph Autenticacao["🔐 Autenticação"]
        USER["👤 Usuário"] -->|POST /auth/login| LOGIN["Login"]
        LOGIN -->|validar credenciais| JWT["Gera JWT"]
        JWT -->|Bearer Token| TOKEN["Token"]
    end

    subgraph CRUD["📝 CRUD de Cliente"]
        TOKEN -->|Authorization Bearer| FILTER["JWT Filter"]
        FILTER -->|valida token| CRUD_OP["CRUD Operations"]
        CRUD_OP -->|POST| CREATE["Create"]
        CRUD_OP -->|GET| READ["Read"]
        CRUD_OP -->|PUT| UPDATE["Update"]
        CRUD_OP -->|DELETE| DELETE["Delete"]
        CRUD_OP -->|POST /batch| BATCH["Batch Operations"]
    end

    subgraph Database["🗄️ Persistência"]
        CREATE --> ORACLE["Oracle DB"]
        READ --> ORACLE
        UPDATE --> ORACLE
        DELETE --> ORACLE
        BATCH --> ORACLE
    end

    Autenticacao --> CRUD
    CRUD --> Database

    style Autenticacao fill:#ff6b6b,color:#fff
    style CRUD fill:#4dabf7,color:#fff
    style Database fill:#9b59b6,color:#fff
```

---

## 🔑 Conceitos-Chave

### **Segurança JWT**
- Token gerado em `auth-service`
- Validado em `JwtFilter` (comum a todos os serviços)
- Claims: `username`, `role`, `iat`, `exp`

### **Padrão de Microserviços**
- **auth-service**: Autenticação e geração de JWT
- **cliente-service**: CRUD de clientes
- **common-security**: Biblioteca compartilhada (JWT, filtros, utilidades)

### **Stack Técnico**
```
Framework:   Spring Boot 3.2.5
Language:    Java 17
Database:    Oracle (Docker)
Auth:        JWT (JJWT 0.12.5)
Testing:     JUnit 5
Docker:      Docker Compose
```

---

## 🚀 Quick Start

```bash
# 1. Compilar o projeto inteiro
mvn clean package

# 2. Subir infraestrutura (Oracle)
docker-compose up -d

# 3. Rodar os serviços
# Terminal 1: auth-service
cd auth-service && mvn spring-boot:run

# Terminal 2: cliente-service
cd cliente-service && mvn spring-boot:run

# 4. Testar endpoints
# Autenticar
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# Criar cliente (use o token retornado)
curl -X POST http://localhost:8082/api/clientes \
  -H "Authorization: Bearer <TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"nome":"João","email":"joao@example.com","telefone":"11999999999","endereco":{"logradouro":"Rua A","numero":"123"}}'
```

---

## 📖 Ordem Recomendada de Leitura

```mermaid
sequenceDiagram
    participant Você
    participant Docs
    participant Código

    Você->>Docs: Lê 01-visao-geral.md
    Note over Você: Entende a big picture
    
    Você->>Docs: Lê 05-microservices-architecture.md
    Note over Você: Visualiza componentes
    
    Você->>Docs: Lê 07-modelo-dominio.md
    Note over Você: Conhece as entidades
    
    Você->>Docs: Lê 02-fluxo-autenticacao.md
    Note over Você: Compreende JWT
    
    Você->>Docs: Lê 03-fluxo-crud-cliente.md
    Note over Você: Entende operações básicas
    
    Você->>Docs: Lê 04-fluxo-batch-clientes.md
    Note over Você: Aprende operações em lote
    
    Você->>Docs: Lê 06-infra-docker.md
    Note over Você: Entende deployment
    
    Você->>Código: Explora AuthService.java
    Note over Você: Vê implementação
    
    Você->>Código: Explora ClienteService.java
    Note over Você: Aprende patterns
    
    Você->>Você: Executa projeto localmente
    Note over Você: Prática hands-on
```

---

## 📋 Checklist de Aprendizagem

- [ ] Li a visão geral do projeto
- [ ] Entendi a arquitetura de microserviços
- [ ] Compreendi o modelo de domínio
- [ ] Aprendi como funciona a autenticação JWT
- [ ] Entendi os fluxos CRUD
- [ ] Conheço o padrão de operações em batch
- [ ] Consigo levantar a infra com Docker
- [ ] Compilei o projeto com sucesso
- [ ] Rodei os serviços localmente
- [ ] Testei endpoints com Postman/curl
- [ ] Explorei a estrutura do código
- [ ] Entendo como adicionar novas funcionalidades

---

## 🔗 Referências Rápidas

| Recurso | Link |
|---------|------|
| **Spring Boot** | https://spring.io/projects/spring-boot |
| **Spring Security** | https://spring.io/projects/spring-security |
| **JWT (JJWT)** | https://github.com/jwtk/jjwt |
| **Docker Compose** | https://docs.docker.com/compose/ |
| **Oracle Database** | https://www.oracle.com/database/ |

---

## 💬 Dúvidas Frequentes

**P: Por onde devo começar?**
R: Comece pelo `01-visao-geral.md` e siga o roteiro sequencialmente.

**P: Preciso entender Spring Boot antes?**
R: Conhecimento básico de Spring Boot e REST APIs é recomendado.

**P: Como faço deploy em produção?**
R: Veja `06-infra-docker.md` para padrões de containerização e orquestração.

**P: Onde encontro testes?**
R: Cada módulo tem pasta `src/test` com exemplos de testes unitários.

---

## ✨ Próximos Passos

Após completar este roteiro:

1. **Contribuir**: Abra issues e PRs para melhorias
2. **Expandir**: Adicione novos serviços ou funcionalidades
3. **Otimizar**: Implemente cache, rate limiting, etc.
4. **Publicar**: Suba a imagem Docker para registro privado/público

---

**Última atualização**: 17/03/2026
**Versão**: 1.0.0
**Autor**: Arquitetura de Microserviços - Java 17 + JWT + Oracle

🎉 **Boa sorte em sua jornada de aprendizado!** 🎉

