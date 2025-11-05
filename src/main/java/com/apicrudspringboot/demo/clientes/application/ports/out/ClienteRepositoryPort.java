package com.apicrudspringboot.demo.clientes.application.ports.out;

import java.util.List;
import java.util.Optional;
import com.apicrudspringboot.demo.clientes.domain.model.Cliente;

public interface ClienteRepositoryPort {
    List<Cliente> findAll();
    Optional<Cliente> findById(Long id);
    Cliente save(Cliente cliente);
    void deleteById(Long id);
}
