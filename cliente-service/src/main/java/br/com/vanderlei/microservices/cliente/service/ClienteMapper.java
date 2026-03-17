package br.com.vanderlei.microservices.cliente.service;

import br.com.vanderlei.microservices.cliente.api.*;
import br.com.vanderlei.microservices.cliente.domain.model.Cliente;
import br.com.vanderlei.microservices.cliente.domain.model.EnderecoCliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public Cliente toEntity(ClienteRequest request) {
        Cliente cliente = new Cliente();
        cliente.setNome(request.getNome());
        cliente.setEmail(request.getEmail());
        cliente.setTelefone(request.getTelefone());
        if (request.getEndereco() != null) {
            cliente.setEndereco(toEnderecoEntity(request.getEndereco()));
        }
        return cliente;
    }

    public void updateEntity(Cliente cliente, ClienteRequest request) {
        cliente.setNome(request.getNome());
        cliente.setEmail(request.getEmail());
        cliente.setTelefone(request.getTelefone());
        if (request.getEndereco() != null) {
            EnderecoCliente endereco = cliente.getEndereco();
            if (endereco == null) {
                endereco = new EnderecoCliente();
            }
            endereco.setLogradouro(request.getEndereco().getLogradouro());
            endereco.setNumero(request.getEndereco().getNumero());
            endereco.setComplemento(request.getEndereco().getComplemento());
            endereco.setBairro(request.getEndereco().getBairro());
            endereco.setCidade(request.getEndereco().getCidade());
            endereco.setEstado(request.getEndereco().getEstado());
            endereco.setCep(request.getEndereco().getCep());
            cliente.setEndereco(endereco);
        }
    }

    public ClienteResponse toResponse(Cliente cliente) {
        ClienteResponse response = new ClienteResponse();
        response.setId(cliente.getId());
        response.setNome(cliente.getNome());
        response.setEmail(cliente.getEmail());
        response.setTelefone(cliente.getTelefone());
        if (cliente.getEndereco() != null) {
            EnderecoResponse enderecoResponse = new EnderecoResponse();
            enderecoResponse.setId(cliente.getEndereco().getId());
            enderecoResponse.setLogradouro(cliente.getEndereco().getLogradouro());
            enderecoResponse.setNumero(cliente.getEndereco().getNumero());
            enderecoResponse.setComplemento(cliente.getEndereco().getComplemento());
            enderecoResponse.setBairro(cliente.getEndereco().getBairro());
            enderecoResponse.setCidade(cliente.getEndereco().getCidade());
            enderecoResponse.setEstado(cliente.getEndereco().getEstado());
            enderecoResponse.setCep(cliente.getEndereco().getCep());
            response.setEndereco(enderecoResponse);
        }
        return response;
    }

    private EnderecoCliente toEnderecoEntity(EnderecoRequest request) {
        EnderecoCliente endereco = new EnderecoCliente();
        endereco.setLogradouro(request.getLogradouro());
        endereco.setNumero(request.getNumero());
        endereco.setComplemento(request.getComplemento());
        endereco.setBairro(request.getBairro());
        endereco.setCidade(request.getCidade());
        endereco.setEstado(request.getEstado());
        endereco.setCep(request.getCep());
        return endereco;
    }
}
