package br.com.vanderlei.microservices.cliente.repository;

import br.com.vanderlei.microservices.cliente.domain.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByEmail(String email);

    List<Cliente> findByEmailIn(Collection<String> emails);
}
