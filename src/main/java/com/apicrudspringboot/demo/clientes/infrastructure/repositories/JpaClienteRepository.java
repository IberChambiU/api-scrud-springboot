package com.apicrudspringboot.demo.clientes.infrastructure.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.apicrudspringboot.demo.clientes.infrastructure.entities.ClienteEntity;

@Repository
public interface JpaClienteRepository extends JpaRepository<ClienteEntity, Long> {

}
