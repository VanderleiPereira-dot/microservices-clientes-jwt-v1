# Modelo de Dominio

```mermaid
classDiagram
    class Cliente {
        Long id
        String nome
        String email
        String telefone
    }

    class EnderecoCliente {
        Long id
        String logradouro
        String numero
        String complemento
        String bairro
        String cidade
        String estado
        String cep
    }

    Cliente "1" --> "1" EnderecoCliente
```
