# Microservices Architecture - Clientes + EnderecoCliente

Projeto de estudo em **Microservices Architecture** usando o mesmo dominio dos exemplos anteriores:

- **Cliente**
- **EnderecoCliente**
- **CRUD**
- **Batch de clientes**
- **Oracle em Docker**
- **JWT**
- **BCrypt**
- **Swagger/OpenAPI**

## Estrutura

```text
microservices-clientes-jwt-v1
├── common-security
├── auth-service
├── cliente-service
├── docs
├── docker-compose.yml
└── pom.xml
```

## Microservicos

### 1. auth-service
Responsavel por:
- registrar usuario
- autenticar usuario
- gerar JWT
- armazenar usuarios e senha BCrypt no Oracle

### 2. cliente-service
Responsavel por:
- CRUD de Cliente
- CRUD de EnderecoCliente (embutido no fluxo do cliente)
- cadastro em lote (`/api/clientes/batch`)
- validacao do JWT recebido no header Authorization

### 3. common-security
Biblioteca compartilhada com:
- propriedades JWT
- filtro JWT
- utilitario de token
- DTO do usuario autenticado

## Portas padrao
- auth-service: `8081`
- cliente-service: `8082`

## Subindo o Oracle

```bash
docker compose up -d
```

## Build do projeto

```bash
mvn clean install
```

## Rodando os servicos

### auth-service
```bash
cd auth-service
mvn spring-boot:run
```

### cliente-service
```bash
cd cliente-service
mvn spring-boot:run
```

## Fluxo de uso

1. Registrar um usuario no `auth-service`
2. Fazer login e obter o token JWT
3. Chamar o `cliente-service` com `Authorization: Bearer <token>`

## Exemplo de registro

`POST http://localhost:8081/api/auth/register`

```json
{
  "username": "admin",
  "password": "admin123",
  "role": "ADMIN"
}
```

## Exemplo de login

`POST http://localhost:8081/api/auth/login`

```json
{
  "username": "admin",
  "password": "admin123"
}
```

## Exemplo de criacao de cliente

`POST http://localhost:8082/api/clientes`

```json
{
  "nome": "Maria Silva",
  "email": "maria.silva@empresa.com",
  "telefone": "11999990001",
  "endereco": {
    "logradouro": "Rua A",
    "numero": "100",
    "complemento": "Apto 12",
    "bairro": "Centro",
    "cidade": "Osasco",
    "estado": "SP",
    "cep": "06010000"
  }
}
```

## Exemplo de batch

`POST http://localhost:8082/api/clientes/batch`

```json
[
  {
    "nome": "Joao Santos",
    "email": "joao.santos@empresa.com",
    "telefone": "11999990002",
    "endereco": {
      "logradouro": "Rua B",
      "numero": "200",
      "bairro": "Vila Yara",
      "cidade": "Osasco",
      "estado": "SP",
      "cep": "06028000"
    }
  },
  {
    "nome": "Ana Costa",
    "email": "ana.costa@empresa.com",
    "telefone": "11999990003",
    "endereco": {
      "logradouro": "Rua C",
      "numero": "300",
      "bairro": "Centro",
      "cidade": "Barueri",
      "estado": "SP",
      "cep": "06400000"
    }
  }
]
```

## Observacoes

- Para estudo, os dois microservicos usam o **mesmo Oracle local**, mas com tabelas separadas.
- Em um cenario enterprise, cada microservico idealmente teria o proprio banco/schema.
- O projeto foi preparado estruturalmente, mas pode exigir pequenos ajustes de build no seu ambiente.
