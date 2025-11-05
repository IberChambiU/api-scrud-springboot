package com.apicrudspringboot.demo.clientes.application.ports.in;

import java.util.List;
import java.util.Optional;

import com.apicrudspringboot.demo.clientes.domain.model.Cliente;

public interface ClienteServicePort {
    List<Cliente> getAll();
    Optional<Cliente> getById(Long id);
    Cliente create(Cliente cliente);
    Cliente update(Long id, Cliente cliente);
    void delete(Long id);
}
