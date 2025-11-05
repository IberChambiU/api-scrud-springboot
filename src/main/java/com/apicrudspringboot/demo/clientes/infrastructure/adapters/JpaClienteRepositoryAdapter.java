package com.apicrudspringboot.demo.clientes.infrastructure.adapters;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.apicrudspringboot.demo.clientes.application.ports.out.ClienteRepositoryPort;
import com.apicrudspringboot.demo.clientes.domain.model.Cliente;
import com.apicrudspringboot.demo.clientes.infrastructure.entities.ClienteEntity;
import com.apicrudspringboot.demo.clientes.infrastructure.mappers.ClienteMapper;
import com.apicrudspringboot.demo.clientes.infrastructure.repositories.JpaClienteRepository;

@Component
public class JpaClienteRepositoryAdapter implements ClienteRepositoryPort {

    private final JpaClienteRepository jpaRepo;

    public JpaClienteRepositoryAdapter(JpaClienteRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public List<Cliente> findAll() {
        return jpaRepo.findAll().stream().map(ClienteMapper::toModel).collect(Collectors.toList());
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return jpaRepo.findById(id).map(ClienteMapper::toModel);
    }

    @Override
    public Cliente save(Cliente cliente) {
        ClienteEntity e = ClienteMapper.toEntity(cliente);
        e = jpaRepo.save(e);
        return ClienteMapper.toModel(e);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepo.deleteById(id);
    }
}
