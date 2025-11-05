package com.apicrudspringboot.demo.clientes.application;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.apicrudspringboot.demo.clientes.application.ports.in.ClienteServicePort;
import com.apicrudspringboot.demo.clientes.application.ports.out.ClienteRepositoryPort;
import com.apicrudspringboot.demo.clientes.domain.model.Cliente;

@Service
public class ClienteService implements ClienteServicePort {

    private final ClienteRepositoryPort repository;

    public ClienteService(ClienteRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public List<Cliente> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Cliente> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Cliente create(Cliente cliente) {
        return repository.save(cliente);
    }

    @Override
    public Cliente update(Long id, Cliente cliente) {
        cliente.setId(id);
        return repository.save(cliente);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
