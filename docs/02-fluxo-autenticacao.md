# Fluxo de Autenticacao

```mermaid
sequenceDiagram
    actor Usuario
    participant AuthController
    participant AuthService
    participant UserRepository
    participant Oracle

    Usuario->>AuthController: POST /api/auth/register
    AuthController->>AuthService: register(command)
    AuthService->>AuthService: BCryptPasswordEncoder.encode()
    AuthService->>UserRepository: save(user)
    UserRepository->>Oracle: INSERT app_user
    Oracle-->>UserRepository: ok
    UserRepository-->>AuthService: usuario salvo
    AuthService-->>AuthController: resposta
    AuthController-->>Usuario: 201 Created

    Usuario->>AuthController: POST /api/auth/login
    AuthController->>AuthService: login(command)
    AuthService->>UserRepository: findByUsername(username)
    UserRepository->>Oracle: SELECT app_user
    Oracle-->>UserRepository: usuario
    AuthService->>AuthService: passwordEncoder.matches()
    AuthService->>AuthService: jwtTokenService.generateToken()
    AuthService-->>AuthController: token JWT
    AuthController-->>Usuario: 200 OK + token
```
