package br.com.vanderlei.microservices.cliente.service;

import br.com.vanderlei.microservices.cliente.api.ClienteRequest;
import br.com.vanderlei.microservices.cliente.api.ClienteResponse;
import br.com.vanderlei.microservices.cliente.domain.model.Cliente;
import br.com.vanderlei.microservices.cliente.repository.ClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class ClienteService {

    private final ClienteRepository repository;
    private final ClienteMapper mapper;

    public ClienteService(ClienteRepository repository, ClienteMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public ClienteResponse create(ClienteRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email ja cadastrado");
        }
        Cliente cliente = mapper.toEntity(request);
        return mapper.toResponse(repository.save(cliente));
    }

    @Transactional
    public List<ClienteResponse> createBatch(List<ClienteRequest> requests) {
        Set<String> emails = new HashSet<>();
        for (ClienteRequest request : requests) {
            if (!emails.add(request.getEmail())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email duplicado na mesma requisicao: " + request.getEmail());
            }
        }
        List<Cliente> existing = repository.findByEmailIn(emails);
        if (!existing.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ja existem emails cadastrados na base");
        }
        List<ClienteResponse> responses = new ArrayList<>();
        for (ClienteRequest request : requests) {
            responses.add(mapper.toResponse(repository.save(mapper.toEntity(request))));
        }
        return responses;
    }

    @Transactional(readOnly = true)
    public List<ClienteResponse> findAll() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ClienteResponse findById(Long id) {
        return mapper.toResponse(findEntity(id));
    }

    @Transactional
    public ClienteResponse update(Long id, ClienteRequest request) {
        Cliente cliente = findEntity(id);
        if (!cliente.getEmail().equals(request.getEmail()) && repository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email ja cadastrado");
        }
        mapper.updateEntity(cliente, request);
        return mapper.toResponse(repository.save(cliente));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findEntity(id));
    }

    private Cliente findEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente nao encontrado"));
    }
}
